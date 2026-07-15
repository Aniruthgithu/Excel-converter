package com.student.analysis.service;

import com.student.analysis.entity.StudentPerformance;
import com.student.analysis.repository.StudentPerformanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentPerformanceRepository repository;
    private final ExcelService excelService;

    @Transactional
    public StudentPerformance save(StudentPerformance student) {
        StudentPerformance saved = repository.save(student);
        repository.flush();
        excelService.regenerateExcelFromDatabase();
        return saved;
    }

    @Transactional(readOnly = true)
    public List<StudentPerformance> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<StudentPerformance> getById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public StudentPerformance update(Long id, StudentPerformance updatedStudent) {
        return repository.findById(id).map(existing -> {
            existing.setName(updatedStudent.getName());
            existing.setAge(updatedStudent.getAge());
            existing.setClassName(updatedStudent.getClassName());
            existing.setSchoolName(updatedStudent.getSchoolName());
            existing.setStream(updatedStudent.getStream());
            existing.setCategory(updatedStudent.getCategory());
            existing.setStudyHabit(updatedStudent.getStudyHabit());
            existing.setDuration(updatedStudent.getDuration());
            existing.setHobbies(updatedStudent.getHobbies());
            existing.setSleepingTime(updatedStudent.getSleepingTime());
            existing.setRegularActivity(updatedStudent.getRegularActivity());
            existing.setQuarterlyMark(updatedStudent.getQuarterlyMark());
            existing.setHalfYearlyMark(updatedStudent.getHalfYearlyMark());
            existing.setBoardMark(updatedStudent.getBoardMark());
            existing.setWritingPractice(updatedStudent.getWritingPractice());
            existing.setSamplePaper(updatedStudent.getSamplePaper());
            existing.setModeOfStudy(updatedStudent.getModeOfStudy());
            existing.setAttendance(updatedStudent.getAttendance());
            existing.setCoachingAtSchool(updatedStudent.getCoachingAtSchool());
            existing.setParentsInvolvement(updatedStudent.getParentsInvolvement());
            existing.setTravelTime(updatedStudent.getTravelTime());
            existing.setSuggestions(updatedStudent.getSuggestions());
            
            StudentPerformance saved = repository.save(existing);
            repository.flush();
            excelService.regenerateExcelFromDatabase();
            return saved;
        }).orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with ID: " + id);
        }
        repository.deleteById(id);
        repository.flush();
        excelService.regenerateExcelFromDatabase();
    }
}
