package com.mitali.Repository;

import com.mitali.Dto.ERPDto;
import com.mitali.Entity.ERP;
import com.mitali.Entity.Gender;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ErpRepository extends CrudRepository<ERP,Integer> {

    @Query(name = "ERP.getMaleStudents")
    List<ERP> getStudentsByGender(
            @Param("gender") Gender gender
    );

    @Query(name = "ERP.getAllStudentsMarks")
    List<ERP> getStudentsByMarks(
            @Param("start") Double start,
            @Param("end") Double end
    );

    @Query(name = "ERP.getAllStudentsTopper")
    List<ERP> getStudentsByPercentageDesc();

    @Transactional
    @Modifying
    @Query(name = "ERP.UpdateStudentPer")
    int UpdatePercent(
            @Param("sid") Integer sid,
            @Param("percentage") Double percentage

    );

    @Query(name ="ERP.printPdf")
    List<Object[]> printpdfstudent();


}
