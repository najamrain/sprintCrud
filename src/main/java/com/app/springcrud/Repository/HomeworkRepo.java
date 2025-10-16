package com.app.springcrud.Repository;

import com.app.springcrud.Entities.Grade;
import com.app.springcrud.Entities.Homework;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeworkRepo extends JpaRepository<Homework, Long> {


}
