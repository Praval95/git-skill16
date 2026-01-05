package com.doctor.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient")
public class Patient {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int patientId;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String mobileNo;

    @Column(nullable = false)
    private String emailId;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private LocalDateTime bookingDatetime;

    // ------- GETTERS & SETTERS -------
    
    public int getPatientId() {
        return patientId;
    }
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }
    public String getPatientName() {
        return patientName;
    }
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    public String getMobileNo() {
        return mobileNo;
    }
    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
    public String getEmailId() {
        return emailId;
    }
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public LocalDateTime getBookingDatetime() {
        return bookingDatetime;
    }
    public void setBookingDatetime(LocalDateTime bookingDatetime) {
        this.bookingDatetime = bookingDatetime;
    }
}
