package com.app.springcrud.Repository;

import com.app.springcrud.Entities.Skills;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillsEmployeeRepo extends JpaRepository<Skills, Long> {

}
