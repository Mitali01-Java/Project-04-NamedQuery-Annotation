package com.mitali.Service;

import com.mitali.Entity.ERP;
import com.mitali.Entity.Gender;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ErpService {

    public List<ERP> getStudents();

    public ERP SaveStudents(ERP student);

    public List<ERP> GetStudentsByMarks(@Param("start") Double start, @Param("end") Double end);

    public List<ERP> GetClassTopper();
    public List<ERP> GetAllStudents();
}
