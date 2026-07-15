package com.student.analysis.dto;

import com.student.analysis.entity.StudentPerformance;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OcrResponseDto {
    private StudentPerformance studentData;
    private Map<String, Integer> confidenceScores;
    private boolean incompleteForm;
    private String processedImagePath;
}
