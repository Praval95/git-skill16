package com.example.leavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.leavemanagement.model.LeaveBalance;
import java.util.Optional;
import java.util.List;

public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {

    Optional<LeaveBalance> findByEmployeeIdAndLeaveTypeIdAndYear(
            Long employeeId,
            Long leaveTypeId,
            int year
    );

    List<LeaveBalance> findByEmployeeId(Long employeeId);

}
