package com.app.springcrud.Repository;

import com.app.springcrud.Entities.Grade;
import com.app.springcrud.Entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepo extends JpaRepository<Grade, Long> {
    Grade findByStudents(Student studentRecord);
}
