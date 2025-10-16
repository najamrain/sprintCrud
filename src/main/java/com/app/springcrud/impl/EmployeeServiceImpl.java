package com.app.springcrud.impl;
import com.app.springcrud.Entities.*;
import com.app.springcrud.Repository.*;
import com.app.springcrud.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PaymnetsRepo paymnetsRepo;
    @Autowired
    private ReceiverRepo receiverRepo;

    @Autowired
    private SkillsRepo skillsRepo;

    @Autowired
    private Employee_SkillsRepo employeeSkillsRepo;

    @Autowired
    private SkillsEmployeeRepo skillsEmployeeRepo;

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();
    }

    public List<Employee> UpdateOrSaveEmployee() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee UpdateOrSaveEmployee(Long id, Employee employee) {
        Employee emp = employeeRepo.findById(id).get();
        emp.setEmployeeName(employee.getEmployeeName());
        emp.setEmployeeEmail(employee.getEmployeeEmail());
        emp.setEmployeePhone(employee.getEmployeePhone());
        emp.setEmployeeDob(employee.getEmployeeDob());
        emp.setEmployeeCountry(employee.getEmployeeCountry());
        emp.setEmployeeGender(employee.getEmployeeGender());
        emp.setEmployeeGender(employee.getEmployeeGender());
        employeeRepo.save(emp);
        return employee;
    }

    @Override
    public String deleteEmployee(Long id) {
        Employee a = employeeRepo.findById(id).get();
        employeeRepo.delete(a);
        return "Server deleted: " + a.getEmployeeName();
    }

    //
    @Override
    public Payments createPayments(Payments payments) {
        System.out.println("Najam***********" + payments);
        // 1️⃣ Handle Employee entity
        if (payments.getEmployee() != null && payments.getEmployee().getId() != null) {
            Employee emp = employeeRepo.findById(payments.getEmployee().getId())
                    .orElseThrow(() -> new RuntimeException("Employee not found"));
            payments.setEmployee(emp); // attach managed entity
            payments.getEmployee().setPaymentMade(true);
            payments.setEmployeeName(payments.getEmployee().getEmployeeName());

        }
        // 2️⃣ Handle Receiver entity
        if (payments.getReceiver() != null && payments.getReceiver().getId() != null) {
            Receiver rec = receiverRepo.findById(payments.getReceiver().getId())
                    .orElseThrow(() -> new RuntimeException("Receiver not found"));
            payments.setReceiver(rec); // attach managed entity
        }
        if (payments.equalAmount(payments)) {
            payments.getEmployee().setPaymentDone(true);
        }
        // 3️⃣ Save Payments
        paymnetsRepo.save(payments);
        return payments;
    }

    @Override
    public List<Payments> getAllPayments() {
        return paymnetsRepo.findAll();
    }


    @Override
    public String createReceiver(Receiver receiver) {
        receiverRepo.save(receiver);
        return "Receiver created successfully";
    }

    @Override
    public List<Receiver> getAllReceiver() {
        return receiverRepo.findAll();
    }

    @Override
    public String createSkills(Skills skills) {
        skillsRepo.save(skills);
        return "Skills created successfully";
    }

    @Override
    public List<Skills> getAllSkills() {
        return skillsRepo.findAll();
    }

    @Override
    public String createEmployeeSkills(Long employeeId, Long skillsId) {
        if (!employeeSkillsRepo.existsByEmployee_IdAndSkill_Id(employeeId, skillsId)) {
            Employee emp = employeeRepo.findById(employeeId)
                    .orElseThrow(() -> new RuntimeException("Employee with ID " + employeeId + " not found"));

            Skills skills = skillsRepo.findById(skillsId)
                    .orElseThrow(() -> new RuntimeException("Skill with ID " + skillsId + " not found"));
            Employee_Skills employeeSkills = new Employee_Skills();
            employeeSkills.setEmployee(emp);
            employeeSkills.setSkill(skills);
            employeeSkillsRepo.save(employeeSkills);
            return "Employee skills created successfully";

        } else {
            employeeSkillsRepo.findByEmployee_IdAndSkill_Id(employeeId, skillsId);
            return "Employee skills not added";

        }
    }


    @Override
    public List<PaymentEmployeeReceiverDTO> getAllPER() {
        List<Payments> payments = paymnetsRepo.findAll();

        // Map each Payments to DTO
        return payments.stream().map(payment -> {
            PaymentEmployeeReceiverDTO dto = new PaymentEmployeeReceiverDTO();

            // Payment fields
            dto.setPaymentId(payment.getId());
            dto.setTotalAmount(payment.getTotalAmount());
            dto.setPendingAmount(payment.getPendingAmount());

            // Employee fields
            if (payment.getEmployee() != null) {
                dto.setEmployeeId(payment.getEmployee().getId());
                dto.setEmployeeName(payment.getEmployee().getEmployeeName());
                dto.setEmployeeEmail(payment.getEmployee().getEmployeeEmail());
                dto.setEmployeeGender(payment.getEmployee().getEmployeeGender());
            }

            // Receiver fields
            if (payment.getReceiver() != null) {
                dto.setReceiverId(payment.getReceiver().getId());
                dto.setReceiverName(payment.getReceiver().getPersonName());
            }

            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public Payments UpdatePayment(Long id, Payments updatedPayment) {
        Payments existing = paymnetsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        existing.setTotalAmount(updatedPayment.getTotalAmount());
        existing.setPendingAmount(updatedPayment.getPendingAmount());

        // ✅ only if frontend sent valid nested objects
        if (updatedPayment.getEmployee() != null && updatedPayment.getEmployee().getId() != null) {
            Employee emp = employeeRepo.findById(updatedPayment.getEmployee().getId())
                    .orElseThrow(() -> new RuntimeException("Employee not found"));
            existing.setEmployee(emp);
            existing.setEmployeeName(existing.getEmployee().getEmployeeName());
            System.out.println("employee pm" + emp);
//            emp.setPaymentMade(true);
//            employeeRepo.save(emp);
        }
        if (existing.equalAmount(updatedPayment)) {
            existing.getEmployee().setPaymentDone(true);
        }

        if (updatedPayment.getReceiver() != null && updatedPayment.getReceiver().getId() != null) {
            Receiver rec = receiverRepo.findById(updatedPayment.getReceiver().getId())
                    .orElseThrow(() -> new RuntimeException("Receiver not found"));
            existing.setReceiver(rec);
        }

        return paymnetsRepo.save(existing);
    }

    @Override
    public List<Employee_Skills> getEmployeesSkills() {
//        System.out.println("employee baba***" + employeeSkillsRepo.findAll());
        List<Employee_Skills> employeeSkills = employeeSkillsRepo.findAll();
        return employeeSkills;
    }

    @Override
    public Skills createSkillsEmployee(Skills skills) {
        if (skillsRepo.existsBySkillNameAndEmployeeId(skills.getSkillName(), skills.getEmployee().getId())) {
            throw new RuntimeException("Skill name already exists for this employee");
        }
        skillsRepo.save(skills);
        return skills;
    }


    @Override
    public List<Skills> getSkillsEmployee() {
        List<Skills> skillEmployee = skillsEmployeeRepo.findAll();
        return skillEmployee;
    }

    @Override
    public Skills updateSkillsEmployee(Skills skills) {
        if (skillsRepo.existsBySkillNameAndEmployeeId(skills.getSkillName(), skills.getEmployee().getId())) {
            throw new RuntimeException("Skill name already exists for this employee");
        }
            skillsRepo.save(skills);
            return skills;
    }
}
