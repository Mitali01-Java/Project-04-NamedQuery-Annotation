package com.mitali.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NamedQuery(
        name ="ERP.getMaleStudents",
        query = "SELECT e FROM ERP e WHERE e.gender =:gender"
)
@NamedQuery(
        name ="ERP.getAllStudentsMarks",
        query = "SELECT e FROM ERP e WHERE e.percentage BETWEEN :start AND :end"
)
@NamedQuery(
        name ="ERP.getAllStudentsTopper",
        query = "SELECT e FROM ERP e ORDER BY e.percentage DESC"
)
@NamedQuery(
        name = "Student.findAll",
        query = "SELECT e FROM ERP e"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ERP {
    @Id
    private Integer sid;
    private String name;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    private Double percentage;

}
