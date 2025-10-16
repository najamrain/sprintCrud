package com.app.springcrud.Repository;

import com.app.springcrud.Entities.Employee_Skills;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Employee_SkillsRepo extends JpaRepository<Employee_Skills, Long> {
    boolean existsByEmployee_IdAndSkill_Id(Long employeeId, Long skillId);
    Employee_Skills findByEmployee_IdAndSkill_Id(Long employeeId, Long skillsId);
}
