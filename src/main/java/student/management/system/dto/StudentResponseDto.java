package student.management.system.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class StudentResponseDto {
    private Long studentId;
    private String studentName;
    private LocalDate dob;
    private String email;
    private Long departmentId;
    private String departmentName;
}