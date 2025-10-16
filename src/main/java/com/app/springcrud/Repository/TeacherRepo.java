package com.app.springcrud.Repository;
import com.app.springcrud.Entities.Grade;
import com.app.springcrud.Entities.Student;
import com.app.springcrud.Entities.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface TeacherRepo extends JpaRepository<Teacher, Long>{
//    Teacher findByTeacher(Teacher teacher_record);

}
