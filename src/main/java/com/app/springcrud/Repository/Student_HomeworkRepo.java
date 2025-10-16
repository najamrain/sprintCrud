package com.app.springcrud.Repository;
import com.app.springcrud.Entities.Student_Homework;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Student_HomeworkRepo extends JpaRepository<Student_Homework, Long> {
    Boolean existsByHomeworkIdAndStudentId(Long homeworkId, Long studentId);
    Student_Homework findByHomeworkIdAndStudentId(Long homeworkId, Long studentId);
//    @Query("SELECT hs FROM Student_Homework hs WHERE hs.homework.id = :homeworkId")

    List<Student_Homework> findByStudentId(Long studentId);


}
