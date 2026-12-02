package com.mitali.Service;

import com.mitali.Dto.ERPDto;
import com.mitali.Entity.ERP;
import com.mitali.Entity.Gender;
import com.mitali.Repository.ErpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ErpServiceImpl implements ErpService {

    @Autowired
    private ErpRepository erpRepository;


    @Override
    public List<ERP> getStudents() {
        Iterable<ERP> erplist =erpRepository.findAll();
        List<ERP> list = new ArrayList<>();
        erplist.forEach(list::add);
        return list;
    }

    @Override
    public ERP SaveStudents(ERP student) {
        return erpRepository.save(student);
    }

    @Override
    public List<ERP> GetStudentsByMarks(Double start, Double end) {
        return erpRepository.getStudentsByMarks(start, end);
    }

    @Override
    public List<ERP> GetClassTopper() {
        return erpRepository.getStudentsByPercentageDesc();
    }

    @Override
    public List<ERP> GetAllStudents() {
        return StreamSupport.stream(erpRepository.findAll().spliterator(), false).toList();
    }

    @Override
    public int UpdateStudentPerById(Integer sid, Double per) {
        return erpRepository.UpdatePercent(sid,per);
    }

    @Override
    public List<ERPDto> StudentDataprint() {
        return  erpRepository.printpdfstudent()
                .stream()
                .map(obj -> new ERPDto(
                        (String) obj[0],
                        ((Number) obj[1]).doubleValue()
                ))
                .collect(Collectors.toList());
    }


//mmmm



}
