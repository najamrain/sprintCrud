package com.app.springcrud.controllers;
import java.util.List;
import com.app.springcrud.Entities.*;
import com.app.springcrud.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
@RestController
@RequiredArgsConstructor
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public List<Student> getAllTasks() {
        return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public Student createTask(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @PutMapping("/update-student/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
        return studentService.updateStudent(id, student);
    }
    @PutMapping("/update-grade/{id}")
    public Grade updateGrade(@PathVariable Long id, @RequestBody Grade grade){
        return  studentService.updateGrade(id, grade);
    }
    @PostMapping("/delete/{id}")
    public Student deleteStudent(@PathVariable Long id){
        return studentService.deleteStudent(id);
    }

    @PostMapping("/delete-grade/{id}")
    public Grade deleteGrade(@PathVariable Long id){
       return studentService.deleteGrade(id);
    }


    @GetMapping("/fetchStudent/{id}")
    public Student fetchStudent(@PathVariable Long id){
        return studentService.fetchStudent(id);
    }

//    Course function start here
    @GetMapping("/grades")
    public List<Grade> getGrades() {
        return studentService.getAllGrades();
}

    @PostMapping("/create-grade")
    public Grade createGrade(@RequestBody Grade grade) {
        return studentService.createGrade(grade);
    }

    @PutMapping("/assign-students/{gradeId}")
    public Grade assignStudentsToGrade(@PathVariable Long gradeId, @RequestBody List<Student> students) {
        return studentService.assignStudentsToGrade(gradeId, students);
    }

    @GetMapping("/students-grades")
    public List<Grade> getAllStudentsGrades() {
        return studentService.getAllStudentsGrades();
    }
    @PostMapping("/delete-sg-row/{id}")
    public Grade deleteSgRow(@PathVariable Long id){
        return studentService.deleteSgRow(id);
    }


    @PostMapping("/create-teacher")
    public Teacher createTeacher(@RequestBody Teacher teacher){
        return studentService.createTeacher(teacher);

    }
    @PostMapping("/add-teacher-into-grade/{gid}/{tid}")
    public Teacher_Grade addTeacherIntoGrade(@PathVariable Long gid, @PathVariable Long tid){
        return  studentService.addTeacherToGrade(gid,tid);
    }
    @GetMapping("/get-all-teacher")
    public List<Teacher> getAllTeacher(){
       return this.studentService.getAllTeacher();
    }

    @PutMapping("/update-teacher/{id}")
    public Teacher updateTeacher(@PathVariable Long id, @RequestBody Teacher teacher){
        return this.studentService.updateTeacher(id, teacher);
    }

    @GetMapping("/get-assigned-teacher/{id}")
    public List<Teacher_Grade> findAssignedTeacher(@PathVariable Long id){
        return this.studentService.findAssignedTeacher(id);
    }

    @PostMapping("/un-assigned-teacher/{id}")
    public Teacher_Grade unAssignedTeacher(@PathVariable Long id){
        return this.studentService.unAssignedTeacher(id);
    }
    @GetMapping("/get-all-homework")
    public List<Homework> getAllHomework(){
        return this.studentService.getAllHomework();

    }

    @PostMapping("/assign-homework/{studentId}/{homeworkId}")
    public Student_Homework assignHomework(@PathVariable Long studentId, @PathVariable Long homeworkId){
        return  this.studentService.assignHomework(studentId,homeworkId);
    }
    @GetMapping("/get-assigned-homework/{id}")
    public List<Student_Homework> getAssignedHomework(@PathVariable Long id){
        return this.studentService.getAssignedHomework(id);
    }
    @PostMapping("/create-homework")
    public Homework Add_Homework(@RequestBody Homework homework){
        return studentService.createHomework(homework);
    }
    @PostMapping("/delete-teacher/{id}")
    public List<Teacher> deleteTeacher(@PathVariable Long id){
        return this.studentService.deleteTeacher(id);
    }

}