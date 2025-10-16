package com.app.springcrud.Service;
import com.app.springcrud.Entities.*;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    Student createStudent(Student student);
    Student updateStudent(Long id, Student student);
    Student deleteStudent(Long id);
    Student fetchStudent(Long id);
    List<Grade> getAllGrades();
    Grade createGrade(Grade grade);
    Grade assignStudentsToGrade(Long gradeId, List<Student> students);
    List<Grade> getAllStudentsGrades();
    Grade deleteSgRow(Long id);
    Grade updateGrade(Long id, Grade grade);
    Grade deleteGrade(Long id);
    Teacher createTeacher(Teacher teacher);

    Teacher_Grade addTeacherToGrade(Long teacherId, Long gradeId);
    List<Teacher> getAllTeacher();
    Teacher updateTeacher(Long id, Teacher teacher);
    List<Teacher_Grade> findAssignedTeacher(Long id);
    Teacher_Grade unAssignedTeacher(Long id);
    List<Homework> getAllHomework();
    Homework createHomework(Homework homework);
    Student_Homework assignHomework(Long studentId, Long homeworkId);

    List<Student_Homework> getAssignedHomework(Long id);

    List<Teacher> deleteTeacher(Long id);
}
