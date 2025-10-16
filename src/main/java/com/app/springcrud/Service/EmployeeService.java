package com.app.springcrud.Service;
import com.app.springcrud.Entities.*;
import com.app.springcrud.Entities.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployee();
    Employee UpdateOrSaveEmployee(Long id, Employee employee);
    String deleteEmployee(Long id);
    Payments createPayments(Payments payments);
    List<Payments> getAllPayments();
    String createReceiver(Receiver receiver);
    List<Receiver> getAllReceiver();
    String createSkills(Skills skills);
    List<Skills> getAllSkills();
    String createEmployeeSkills(Long employeeId, Long skillsId);
//    PaymentEmployeeReceiverDTO getAllEmployeePaymentReceiver(Payments payments);
    List<PaymentEmployeeReceiverDTO> getAllPER();

    Payments UpdatePayment(Long id, Payments payments);
    List<Employee_Skills> getEmployeesSkills();
    Skills createSkillsEmployee(Skills skills);
    List<Skills> getSkillsEmployee();
    Skills updateSkillsEmployee(Skills skills);
}
