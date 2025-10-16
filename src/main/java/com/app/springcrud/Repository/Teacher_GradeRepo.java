package com.app.springcrud.Repository;
import com.app.springcrud.Entities.Teacher_Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Teacher_GradeRepo extends JpaRepository<Teacher_Grade, Long>{
    Boolean existsByTeacherIdAndGradeId( Long gradeId, Long teacherId);
    Teacher_Grade findByTeacherIdAndGradeId(Long gradeId, Long teacherId);

    @Query("SELECT tg FROM Teacher_Grade tg WHERE tg.grade.id = :gradeId")
    List<Teacher_Grade> findByGradeId(Long gradeId);
//    Boolean findById(Long id);


}
