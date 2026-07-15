package com.student.analysis.service;

import com.student.analysis.entity.StudentPerformance;
import com.student.analysis.repository.StudentPerformanceRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import jakarta.annotation.PostConstruct;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class ExcelService {

    @Value("${app.excel-path}")
    private String excelPath;

    @Autowired
    private StudentPerformanceRepository repository;

    private static final String[] HEADERS = {
        "ID", "Name", "Age", "Class", "School Name", "Stream", "Category", 
        "Study Habit", "Duration", "Hobbies", "Sleeping Time", "Regular Activity", 
        "Quarterly Mark", "Half Yearly Mark", "Board Mark", "Writing Practice", 
        "Sample Paper", "Mode of Study", "Attendance", "Coaching at School", 
        "Parents Involvement", "Travel Time", "Suggestions", "Image Path", "Date Saved"
    };

    @PostConstruct
    public void init() {
        File file = new File(excelPath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        if (!file.exists()) {
            log.info("Excel file does not exist. Creating a new one at {}", file.getAbsolutePath());
            try (Workbook workbook = new XSSFWorkbook();
                 FileOutputStream fos = new FileOutputStream(file)) {
                
                Sheet sheet = workbook.createSheet("Student Performance");
                
                // Style for Header
                Font headerFont = workbook.createFont();
                headerFont.setBold(true);
                headerFont.setFontHeightInPoints((short) 12);
                headerFont.setColor(IndexedColors.WHITE.getIndex());
                
                CellStyle headerStyle = workbook.createCellStyle();
                headerStyle.setFont(headerFont);
                headerStyle.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
                headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
                headerStyle.setAlignment(HorizontalAlignment.CENTER);
                headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
                
                Row headerRow = sheet.createRow(0);
                headerRow.setHeightInPoints(25);
                for (int i = 0; i < HEADERS.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(HEADERS[i]);
                    cell.setCellStyle(headerStyle);
                }

                // Adjust column width
                for (int i = 0; i < HEADERS.length; i++) {
                    sheet.setColumnWidth(i, 4000);
                }
                
                workbook.write(fos);
                log.info("Excel file initialized successfully!");
            } catch (IOException e) {
                log.error("Failed to initialize Excel file: {}", e.getMessage());
            }
        }
    }

    public synchronized void regenerateExcelFromDatabase() {
        File file = new File(excelPath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        List<StudentPerformance> students = repository.findAll();

        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(file)) {
            
            Sheet sheet = workbook.createSheet("Student Performance");
            
            // Style for Header
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            
            Row headerRow = sheet.createRow(0);
            headerRow.setHeightInPoints(25);
            for (int i = 0; i < HEADERS.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(HEADERS[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 4000);
            }

            CellStyle centerStyle = workbook.createCellStyle();
            centerStyle.setAlignment(HorizontalAlignment.CENTER);

            int rowNum = 1;
            for (StudentPerformance student : students) {
                Row row = sheet.createRow(rowNum++);
                
                row.createCell(0).setCellValue(student.getId() != null ? student.getId() : rowNum);
                row.createCell(1).setCellValue(student.getName());
                
                Cell ageCell = row.createCell(2);
                if (student.getAge() != null) ageCell.setCellValue(student.getAge());
                ageCell.setCellStyle(centerStyle);

                row.createCell(3).setCellValue(student.getClassName());
                row.createCell(4).setCellValue(student.getSchoolName());
                row.createCell(5).setCellValue(student.getStream());
                row.createCell(6).setCellValue(student.getCategory());
                row.createCell(7).setCellValue(student.getStudyHabit());
                row.createCell(8).setCellValue(student.getDuration());
                row.createCell(9).setCellValue(student.getHobbies());
                row.createCell(10).setCellValue(student.getSleepingTime());
                row.createCell(11).setCellValue(student.getRegularActivity());

                Cell qMark = row.createCell(12);
                if (student.getQuarterlyMark() != null) qMark.setCellValue(student.getQuarterlyMark());
                qMark.setCellStyle(centerStyle);

                Cell hMark = row.createCell(13);
                if (student.getHalfYearlyMark() != null) hMark.setCellValue(student.getHalfYearlyMark());
                hMark.setCellStyle(centerStyle);

                Cell bMark = row.createCell(14);
                if (student.getBoardMark() != null) bMark.setCellValue(student.getBoardMark());
                bMark.setCellStyle(centerStyle);

                row.createCell(15).setCellValue(student.getWritingPractice());
                row.createCell(16).setCellValue(student.getSamplePaper());
                row.createCell(17).setCellValue(student.getModeOfStudy());
                row.createCell(18).setCellValue(student.getAttendance());
                row.createCell(19).setCellValue(student.getCoachingAtSchool());
                row.createCell(20).setCellValue(student.getParentsInvolvement());
                row.createCell(21).setCellValue(student.getTravelTime());
                row.createCell(22).setCellValue(student.getSuggestions());
                row.createCell(23).setCellValue(student.getImagePath());
                
                Cell dateCell = row.createCell(24);
                if (student.getCreatedAt() != null) {
                    dateCell.setCellValue(student.getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                } else {
                    dateCell.setCellValue(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                }
                dateCell.setCellStyle(centerStyle);
            }

            workbook.write(fos);
            log.info("Successfully regenerated Excel file with {} records.", students.size());
        } catch (Exception e) {
            log.error("Failed to regenerate Excel file: {}", e.getMessage(), e);
        }
    }
    
    public File getExcelFile() {
        return new File(excelPath);
    }
}
