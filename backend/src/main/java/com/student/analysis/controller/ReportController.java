package com.student.analysis.controller;

import com.student.analysis.entity.StudentPerformance;
import com.student.analysis.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/report")
@RequiredArgsConstructor
public class ReportController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getReport() {
        List<StudentPerformance> allStudents = studentService.getAll();
        
        Map<String, Object> report = new HashMap<>();
        
        report.put("totalStudents", allStudents.size());
        
        // Distribution by Stream
        Map<String, Long> streamDistribution = allStudents.stream()
                .filter(s -> s.getStream() != null)
                .collect(Collectors.groupingBy(StudentPerformance::getStream, Collectors.counting()));
        report.put("streamDistribution", streamDistribution);
        
        // Distribution by School Category
        Map<String, Long> categoryDistribution = allStudents.stream()
                .filter(s -> s.getCategory() != null)
                .collect(Collectors.groupingBy(StudentPerformance::getCategory, Collectors.counting()));
        report.put("categoryDistribution", categoryDistribution);
        
        // Distribution by Attendance
        Map<String, Long> attendanceDistribution = allStudents.stream()
                .filter(s -> s.getAttendance() != null)
                .collect(Collectors.groupingBy(StudentPerformance::getAttendance, Collectors.counting()));
        report.put("attendanceDistribution", attendanceDistribution);

        return ResponseEntity.ok(report);
    }
}
