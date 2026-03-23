package com.example.sra;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class DataStore {

    public AtomicLong studentSeq = new AtomicLong();
    public AtomicLong facultySeq = new AtomicLong();
    public AtomicLong courseSeq = new AtomicLong();
    public AtomicLong enrollSeq = new AtomicLong();
    public AtomicLong feesSeq = new AtomicLong();
    public AtomicLong marksSeq = new AtomicLong();

    public Map<Long, Student> students = new ConcurrentHashMap<>();
    public Map<Long, Faculty> faculty = new ConcurrentHashMap<>();
    public Map<Long, Course> courses = new ConcurrentHashMap<>();
    public Map<Long, Enrollment> enrollments = new ConcurrentHashMap<>();
    public Map<Long, FeesRecord> fees = new ConcurrentHashMap<>();
    public Map<Long, MarksEntry> marks = new ConcurrentHashMap<>();
}
