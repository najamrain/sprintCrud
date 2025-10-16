
package com.app.springcrud.Entities;
import com.app.springcrud.Repository.TeacherRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 import javax.persistence.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class  Student_Homework {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Student student;
    @ManyToOne
    private Homework homework;
}
