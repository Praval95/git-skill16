package com.example.leavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.leavemanagement.model.LeaveType;
import java.util.Optional;

public interface LeaveTypeRepository extends JpaRepository<LeaveType, Long> {

    Optional<LeaveType> findByName(String name);

}
