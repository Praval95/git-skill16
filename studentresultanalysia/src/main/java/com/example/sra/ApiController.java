package com.example.sra;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final DataStore ds;

    public ApiController(DataStore ds) {
        this.ds = ds;
    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student s) {
        s.id = ds.studentSeq.incrementAndGet();
        ds.students.put(s.id, s);
        return s;
    }

    @PostMapping("/faculty")
    public Faculty createFaculty(@RequestBody Faculty f) {
        f.id = ds.facultySeq.incrementAndGet();
        ds.faculty.put(f.id, f);
        return f;
    }

    @PostMapping("/courses")
    public Course createCourse(@RequestBody Course c) {
        c.id = ds.courseSeq.incrementAndGet();
        ds.courses.put(c.id, c);
        return c;
    }

    @PostMapping("/enrollments")
    public Enrollment enroll(@RequestBody Enrollment e) {
        e.id = ds.enrollSeq.incrementAndGet();
        e.status = "ENROLLED";
        ds.enrollments.put(e.id, e);
        return e;
    }

    @PostMapping("/marks")
    public MarksEntry enterMarks(@RequestBody MarksEntry m) {
        m.id = ds.marksSeq.incrementAndGet();
        m.total = m.internalMarks + m.externalMarks;
        m.pass = m.total >= 40;

        if (m.total >= 90) m.grade = "A+";
        else if (m.total >= 75) m.grade = "A";
        else if (m.total >= 60) m.grade = "B";
        else if (m.total >= 50) m.grade = "C";
        else m.grade = "F";

        ds.marks.put(m.id, m);
        return m;
    }

    @GetMapping("/analysis/student/{id}")
    public Map<String, Object> studentResult(
            @PathVariable long id,
            @RequestParam int semester) {

        List<MarksEntry> marks = ds.marks.values().stream()
                .filter(m -> m.studentId == id && m.semester == semester)
                .collect(Collectors.toList());

        int total = marks.stream().mapToInt(m -> m.total).sum();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("student", ds.students.get(id));
        result.put("semester", semester);
        result.put("marks", marks);
        result.put("totalMarks", total);

        return result;
    }

    @GetMapping("/analysis/semester/{sem}/toppers")
    public List<Map<String, Object>> toppers(@PathVariable int sem) {

        Map<Long, Integer> totals = new HashMap<>();

        ds.marks.values().stream()
                .filter(m -> m.semester == sem)
                .forEach(m ->
                        totals.merge(m.studentId, m.total, Integer::sum)
                );

        return totals.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(3)
                .map(e -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("student", ds.students.get(e.getKey()));
                    map.put("totalMarks", e.getValue());
                    return map;
                })
                .collect(Collectors.toList());
    }
}
