package com.mineops.entity;

import javax.persistence.*;

@Entity
@Table(name="minesite")
public class MineSite {

    @Id
    private int mineId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String status; // ACTIVE / INACTIVE

    // Getters & Setters
    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
