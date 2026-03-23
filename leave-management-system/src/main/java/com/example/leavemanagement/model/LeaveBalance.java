package com.example.leavemanagement.model;

import jakarta.persistence.*;

@Entity
@Table(
    name = "leave_balances",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"employee_id", "leave_type_id", "year"})
    }
)
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many balances belong to one employee
    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    // Many balances belong to one leave type
    @ManyToOne
    @JoinColumn(name = "leave_type_id", nullable = false)
    private LeaveType leaveType;

    @Column(nullable = false)
    private int year;

    @Column(name = "total_allocated", nullable = false)
    private int totalAllocated;

    @Column(name = "total_used")
    private int totalUsed = 0;

    @Column(name = "total_remaining", nullable = false)
    private int totalRemaining;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public LeaveType getLeaveType() {
		return leaveType;
	}

	public void setLeaveType(LeaveType leaveType) {
		this.leaveType = leaveType;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getTotalAllocated() {
		return totalAllocated;
	}

	public void setTotalAllocated(int totalAllocated) {
		this.totalAllocated = totalAllocated;
	}

	public int getTotalUsed() {
		return totalUsed;
	}

	public void setTotalUsed(int totalUsed) {
		this.totalUsed = totalUsed;
	}

	public int getTotalRemaining() {
		return totalRemaining;
	}

	public void setTotalRemaining(int totalRemaining) {
		this.totalRemaining = totalRemaining;
	}

	public LeaveBalance() {}

    // Generate getters and setters
}
