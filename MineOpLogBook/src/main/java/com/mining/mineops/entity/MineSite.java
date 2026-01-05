package com.mining.mineops.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "mine_site")
public class MineSite {

    @Id
    @Column(name = "mine_id")
    private int mineId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "location", nullable = false)
    private String location;

    @Column(name = "status", nullable = false)
    private String status;

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return mineId + " | " + name + " | " + location + " | " + status;
    }
}
