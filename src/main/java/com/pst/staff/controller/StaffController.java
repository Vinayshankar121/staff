package com.pst.staff.controller;


import com.pst.staff.entity.StaffEntity;
import com.pst.staff.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/staff")
public class StaffController {
    @Autowired
    private StaffService staffService;
    @GetMapping("/{id}")
    public Optional<StaffEntity> getByEmail(@PathVariable Long id){
        return staffService.getById(id);
    }


    @GetMapping("/get")
    public List<StaffEntity> getAll(){
        return staffService.getAll();
    }

    @GetMapping("/join")
    public List<Object[]> getJoinData(){
        return staffService.getJoinData();
    }
}
