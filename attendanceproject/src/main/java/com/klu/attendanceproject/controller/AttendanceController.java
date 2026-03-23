package com.klu.attendanceproject.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private List<Attendance> list = new ArrayList<>();
    private int idCounter = 100;

    // CREATE
    @PostMapping
    public ResponseEntity<Attendance> add(@RequestBody Attendance a) {
        a.setId(++idCounter);
        a.setLastUpdated(LocalDateTime.now().toString());
        list.add(a);
        return new ResponseEntity<>(a, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public List<Attendance> getAll() {
        return list;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        for (Attendance a : list) {
            if (a.getId() == id) {
                return ResponseEntity.ok(a);
            }
        }
        return ResponseEntity.status(404).body("Attendance record not found");
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id,
                                    @RequestBody Attendance newData) {
        for (Attendance a : list) {
            if (a.getId() == id) {
                a.setName(newData.getName());
                a.setSection(newData.getSection());
                a.setAttendancePercent(newData.getAttendancePercent());
                a.setLastUpdated(LocalDateTime.now().toString());
                return ResponseEntity.ok(a);
            }
        }
        return ResponseEntity.status(404).body("Attendance record not found");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        Iterator<Attendance> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return ResponseEntity.ok("Record deleted successfully");
            }
        }
        return ResponseEntity.status(404).body("Attendance record not found");
    }

    // SEARCH
    @GetMapping("/search")
    public List<Attendance> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String section) {

        List<Attendance> result = new ArrayList<>();

        for (Attendance a : list) {
            boolean matchName =
                    (name == null || a.getName().toLowerCase().contains(name.toLowerCase()));
            boolean matchSection =
                    (section == null || a.getSection().equalsIgnoreCase(section));

            if (matchName && matchSection) {
                result.add(a);
            }
        }
        return result;
    }
}

/* ===== MODEL CLASS (inside same file – sir-friendly) ===== */
class Attendance {

    private int id;
    private String name;
    private String section;
    private double attendancePercent;
    private String lastUpdated;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public double getAttendancePercent() { return attendancePercent; }
    public void setAttendancePercent(double attendancePercent) {
        this.attendancePercent = attendancePercent;
    }

    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
