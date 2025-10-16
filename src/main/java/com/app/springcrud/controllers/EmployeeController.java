package com.app.springcrud.controllers;
import com.app.springcrud.Entities.*;
import com.app.springcrud.Repository.SkillsEmployeeRepo;
import com.app.springcrud.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;


@RestController
@RequiredArgsConstructor
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService; // final + constructor injection
    @Autowired
    private SkillsEmployeeRepo skillsEmployeeRepo;

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
      return this.employeeService.getAllEmployee();
    }

    @PostMapping("/createemployee")
    public Employee CreateEmployee(@RequestBody Employee employee){
        return this.employeeService.createEmployee(employee);
    }
    @PostMapping("createpayment")
    public Payments CreatePayment(@RequestBody Payments payments){
       return this.employeeService.createPayments(payments);
    }
    @GetMapping("/getallpayments")
    public List<Payments> getAllPayments(){
        return this.employeeService.getAllPayments();
    }
    @PutMapping("/updatepayment/{id}")
    public Payments updatePayment(@PathVariable Long id, @RequestBody Payments payments) {
       return employeeService.UpdatePayment(id, payments);
    }
    @GetMapping("/getallper")
    public List<PaymentEmployeeReceiverDTO> getAllPER(){
        return this.employeeService.getAllPER();
    }
    
    @PostMapping("createreceivedby")
    public String CreatePayment(@RequestBody Receiver receiver){
       return this.employeeService.createReceiver(receiver);
    }
     @GetMapping("getallreceiver")
     public List<Receiver> getAllReceiver(){
        return employeeService.getAllReceiver();
     }
    @PostMapping("createskills")
    public String CreateSkills(@RequestBody Skills skills){
        return this.employeeService.createSkills(skills);
    }
    @GetMapping("getallskills")
    public List<Skills> getAllSkills(){
        return employeeService.getAllSkills();
    }
    @PutMapping("/updateemployee/{id}")
    public Employee UpdateOrSaveEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return this.employeeService.UpdateOrSaveEmployee(id,employee);
    }
    @PostMapping("/deleteserver/{id}")
    public String deleteEmployee(@PathVariable Long id){
        return this.employeeService.deleteEmployee(id);
    }

    @PostMapping("createemployeeskills/{employeeId}/{skillsId}")
    public String  CreateEmployeesSkills(@PathVariable Long employeeId, @PathVariable Long skillsId){
        return employeeService.createEmployeeSkills(employeeId,skillsId);
    }
    @GetMapping("/getemployeeskills")
    public List<Employee_Skills> getEmployeesSkills(){
        return this.employeeService.getEmployeesSkills();
    }
    @PostMapping("createskillsemployee")
    public  Skills createSkillsEmployee(@RequestBody Skills skills){
        return this.employeeService.createSkillsEmployee(skills);
    }
    @GetMapping("getskillsemployee")
    public List<Skills> getSkillsEmployee(){
        return employeeService.getSkillsEmployee();
    }
    @PutMapping("skillsupdate")
    public ResponseEntity<Skills> skillsUpdate(@RequestBody Skills skills){
        Skills updated = employeeService.updateSkillsEmployee(skills);
        return ResponseEntity.ok(updated);
    }
}
