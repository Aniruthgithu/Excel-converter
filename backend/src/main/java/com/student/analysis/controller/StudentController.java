package com.student.analysis.controller;

import com.student.analysis.entity.StudentPerformance;
import com.student.analysis.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<StudentPerformance> saveStudent(@RequestBody StudentPerformance student) {
        StudentPerformance saved = studentService.save(student);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/all")
    public ResponseEntity<List<StudentPerformance>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentPerformance> updateStudent(@PathVariable Long id, @RequestBody StudentPerformance student) {
        try {
            StudentPerformance updated = studentService.update(id, student);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        try {
            studentService.delete(id);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
