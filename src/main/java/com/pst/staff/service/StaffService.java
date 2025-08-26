package com.pst.staff.service;


import com.pst.staff.entity.StaffEntity;
import com.pst.staff.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    public Optional<StaffEntity> getById(Long id){
        return staffRepository.findById(id);

    }

    public List<StaffEntity> getAll(){
        return staffRepository.findAll();
    }

    public List<Object[]> getJoinData(){
        return staffRepository.getStaffStatus();
    }
}
