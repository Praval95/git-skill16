package com.example.sra;

class Student {
    public long id;
    public String rollNo;
    public String name;
    public String dept;
    public int batchYear;
}

class Faculty {
    public long id;
    public String empId;
    public String name;
    public String dept;
}

class Course {
    public long id;
    public String code;
    public String title;
    public int credits;
    public long facultyId;
}

class Enrollment {
    public long id;
    public long studentId;
    public long courseId;
    public int semester;
    public String status;
}

class FeesRecord {
    public long id;
    public long studentId;
    public int semester;
    public double totalFee;
    public double paidFee;
    public String status;
}

class MarksEntry {
    public long id;
    public long studentId;
    public long courseId;
    public int semester;
    public int internalMarks;
    public int externalMarks;
    public int total;
    public String grade;
    public boolean pass;
}
