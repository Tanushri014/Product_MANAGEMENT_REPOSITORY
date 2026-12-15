package student.management.system.service;

import student.management.system.dto.StudentRequestDto;
import student.management.system.dto.StudentResponseDto;

public interface StudentService {
	StudentResponseDto createStudent(StudentRequestDto dto);
	StudentResponseDto getStudentById(Long id);
	void deleteStudent(Long id);
	StudentResponseDto updateStudent(Long id, StudentRequestDto dto);
}
