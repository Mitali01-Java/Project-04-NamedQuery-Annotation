package com.mitali.Entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.Subquery;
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
        name = "ERP.findAll",
        query = "SELECT e FROM ERP e"
)
@NamedQuery(
        name = "ERP.UpdateStudentPer",
        query="UPDATE ERP e SET e.percentage =: percentage where e.sid =: sid "

)
@NamedQuery(
        name = "ERP.printPdf",
        query="SELECT e.name,e.percentage FROM ERP e"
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
