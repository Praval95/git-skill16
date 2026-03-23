package com.example.leavemanagement.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.leavemanagement.model.LeaveType;
import com.example.leavemanagement.service.LeaveTypeService;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {

    private final LeaveTypeService leaveTypeService;

    public LeaveTypeController(LeaveTypeService leaveTypeService) {
        this.leaveTypeService = leaveTypeService;
    }

    // GET all leave types
    @GetMapping
    public List<LeaveType> getAllLeaveTypes() {
        return leaveTypeService.getAllLeaveTypes();
    }

    // GET by id
    @GetMapping("/{id}")
    public LeaveType getLeaveTypeById(@PathVariable Long id) {
        return leaveTypeService.getLeaveTypeById(id);
    }

    // CREATE leave type
    @PostMapping
    public LeaveType createLeaveType(@RequestBody LeaveType leaveType) {
        return leaveTypeService.createLeaveType(leaveType);
    }

    // DELETE leave type
    @DeleteMapping("/{id}")
    public void deleteLeaveType(@PathVariable Long id) {
        leaveTypeService.deleteLeaveType(id);
    }
}