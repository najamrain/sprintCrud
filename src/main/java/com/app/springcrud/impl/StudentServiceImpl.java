package com.app.springcrud.impl;
import com.app.springcrud.Entities.*;
import com.app.springcrud.Repository.*;
import com.app.springcrud.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.util.List;

//import static com.ibm.dtfj.javacore.parser.j9.section.classloader.ClassLoaderPatternMatchers.system;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepo studentRepo;
    private final GradeRepo gradeRepo;
    private final GradeRepo gradeStudentRepo;
    private  final TeacherRepo teacherRepo;
    private final Teacher_GradeRepo teacher_gradeRepo;
    private final HomeworkRepo homeworkRepo;
    private  final Student_HomeworkRepo student_homeworkRepo;

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @Override
    public Student createStudent(Student student) {
        System.out.println(student);
        return studentRepo.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student studentRecord = studentRepo.findById(id).get();
        studentRecord.setDataOfBirth(student.getDataOfBirth());
        studentRecord.setPhoto(student.getPhoto());
        studentRecord.setName(student.getName());
        return studentRepo.save(studentRecord);
    }

    @Override
    public Grade updateGrade(Long id, Grade grade){
        Grade gradeRecord=gradeRepo.findById(id).get();
        gradeRecord.setGrade(grade.getGrade());
        return gradeRepo.save(gradeRecord);
    }

    @Override
    @Transactional
    public Student deleteStudent(Long id) {
        Student studentRecord = studentRepo.findById(id).get();
        Grade grade = gradeRepo.findByStudents(studentRecord);
        grade.getStudents().remove(studentRecord);
        gradeRepo.save(grade);
        studentRepo.delete(studentRecord);
        return studentRecord;
    }

    @Override
    public Student fetchStudent(Long id){
        Student studentRecord = studentRepo.findById(id).get();
        return studentRecord;
    }

    @Override
    public List<Grade> getAllGrades() {
        return gradeRepo.findAll();
    }

    @Override
    public Grade createGrade(Grade grade) {
        System.out.println(grade);
        return gradeRepo.save(grade);
    }


    @Override
    public Grade assignStudentsToGrade(Long gradeId, List<Student> students){
        Grade grade = gradeRepo.findById(gradeId).get();
        students.forEach(student -> {
            if(!grade.getStudents().contains(student)){
                grade.getStudents().add(student);
            }
        });
        return gradeRepo.save(grade);
    }


    public  List<Grade> getAllStudentsGrades(){
            return gradeStudentRepo.findAll();
    }

    @Override
    public Grade deleteSgRow(Long id) {
        Grade gradeRecord = gradeRepo.findById(id).get();
        gradeRepo.delete(gradeRecord);
        return gradeRecord;
    }

    @Override
    public Grade deleteGrade(Long id){
        Grade gradeRecord=gradeRepo.findById(id).get();
        gradeRepo.delete(gradeRecord);
        return  gradeRecord;
    }

    @Override
    public Teacher createTeacher(Teacher teacher){
        System.out.println(teacher);
        return teacherRepo.save(teacher);
    }

    @Override
    public Teacher_Grade addTeacherToGrade(Long gradeId, Long teacherId){
        if(!this.teacher_gradeRepo.existsByTeacherIdAndGradeId(teacherId, gradeId)){
            Teacher teacher = teacherRepo.findById(teacherId).get();
            Grade grade = gradeRepo.findById(gradeId).get();
            Teacher_Grade teacher_grade = new Teacher_Grade();
            teacher_grade.setTeacher(teacher);
            teacher_grade.setGrade(grade);
            teacher_grade = teacher_gradeRepo.save(teacher_grade);
            return teacher_grade;
        }
        else{
            return teacher_gradeRepo.findByTeacherIdAndGradeId(teacherId, gradeId);
        }
    }
    @Override
    public List<Teacher> getAllTeacher(){
        return  teacherRepo.findAll();
    }
    @Override
    public Teacher updateTeacher(Long id, Teacher teacher){
       Teacher teacherRecord=teacherRepo.findById(id).get();
       teacherRecord.setName(teacher.getName());
      return teacherRepo.save(teacherRecord);
    }

    @Override
    public List<Teacher_Grade> findAssignedTeacher(Long id){
        List<Teacher_Grade> t=teacher_gradeRepo.findByGradeId(id);
        return t;
    }

    @Override
    public Teacher_Grade unAssignedTeacher(Long id){
        Teacher_Grade t=teacher_gradeRepo.findById(id).get();
        teacher_gradeRepo.delete(t);
        return t;
    }
    @Override
    public  List<Homework> getAllHomework(){
        List<Homework> homework=homeworkRepo.findAll();
        return  homework;
    }

    @Override
    public Homework createHomework(Homework homework) {
        return homeworkRepo.save(homework);
    }

    @Override
    public Student_Homework assignHomework(Long studentId, Long homeworkId){
        if(!this.student_homeworkRepo.existsByHomeworkIdAndStudentId(homeworkId,studentId)){
            Student student=studentRepo.findById(studentId).get();
            Homework homework=homeworkRepo.findById(homeworkId).get();
            Student_Homework student_homework=new Student_Homework();
            student_homework.setHomework(homework);
            student_homework.setStudent(student);
            student_homework = student_homeworkRepo.save(student_homework);
            return student_homework;
        }
        else {
            return student_homeworkRepo.findByHomeworkIdAndStudentId(homeworkId, studentId);
        }

    }
    @Override
    public List<Student_Homework> getAssignedHomework(Long id){
        List<Student_Homework> h=student_homeworkRepo.findByStudentId(id);
        return h;
    }
    @SuppressWarnings("unchecked")
    @Override
    public List<Teacher> deleteTeacher(Long id){
       Teacher t=teacherRepo.findById(id).get();
        teacherRepo.delete(t);
        return (List<Teacher>) t;
    }

}
