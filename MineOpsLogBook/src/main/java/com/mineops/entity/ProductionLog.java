package com.mineops.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "productionlog")
public class ProductionLog {

    @Id
    private int prodId;

    private int mineId;
    private LocalDate logDate;
    private double tonnes;
    private double grade;
    private Integer shiftId; // optional

    public ProductionLog() {}

    public ProductionLog(int prodId, int mineId, LocalDate logDate, double tonnes, double grade, Integer shiftId) {
        this.prodId = prodId;
        this.mineId = mineId;
        this.logDate = logDate;
        this.tonnes = tonnes;
        this.grade = grade;
        this.shiftId = shiftId;
    }

    // Getters & Setters
    public int getProdId() { return prodId; }
    public void setProdId(int prodId) { this.prodId = prodId; }

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

    public double getTonnes() { return tonnes; }
    public void setTonnes(double tonnes) { this.tonnes = tonnes; }

    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }

    public Integer getShiftId() { return shiftId; }
    public void setShiftId(Integer shiftId) { this.shiftId = shiftId; }
}
