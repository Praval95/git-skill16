package com.example.leavemanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "leave_types")
public class LeaveType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    @Column(name = "max_days_per_year", nullable = false)
    private int maxDaysPerYear;

    @Column(name = "is_paid")
    private boolean isPaid = true;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getMaxDaysPerYear() {
		return maxDaysPerYear;
	}

	public void setMaxDaysPerYear(int maxDaysPerYear) {
		this.maxDaysPerYear = maxDaysPerYear;
	}

	public boolean isPaid() {
		return isPaid;
	}

	public void setPaid(boolean isPaid) {
		this.isPaid = isPaid;
	}

	public LeaveType() {}

    // Generate getters and setters
}
