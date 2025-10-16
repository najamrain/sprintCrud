package com.app.springcrud.Repository;

import com.app.springcrud.Entities.Employee_Skills;
import com.app.springcrud.Entities.Skills;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillsRepo extends JpaRepository<Skills, Long> {
boolean existsBySkillNameAndEmployeeId(String skillsName, Long employeeId);
}
