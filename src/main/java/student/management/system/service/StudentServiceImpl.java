package student.management.system.service;

import org.springframework.data.domain.Pageable;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import student.management.system.dto.StudentRequestDto;
import student.management.system.dto.StudentResponseDto;
import student.management.system.entity.Department;
import student.management.system.entity.Student;
import student.management.system.exception.DuplicateResourceException;
import student.management.system.exception.ResourceNotFoundException;
import student.management.system.repository.DepartmentRepository;
import student.management.system.repository.StudentRepository;
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository studentRepository;
	
	private static  final Set<String> ALLOWED_SORT_FIELDS=Set.of("StudentId","studentName", "email", "dob");
	
	private final DepartmentRepository departmentRepository;

	@Override
	 @Transactional
	public StudentResponseDto createStudent(StudentRequestDto dto) {
		// 1. find department (404)
		
		//we get a department id and from that we have to find department name 
		Department dept=departmentRepository.findById(dto.getDepartmentId()).orElseThrow(()->new ResourceNotFoundException("Department not found with id:" + dto.getDepartmentId()));
        // 2. check duplicate email (409)
		if (studentRepository.existsByEmail(dto.getEmail())) {
		    throw new DuplicateResourceException("Student with this email already exists");
		}
		
        // 3. build Student entity
		Student s=new Student();
		s.setDepartment(dept);
		s.setDob(dto.getDob());
		s.setEmail(dto.getEmail());
		s.setStudentName(dto.getStudentName());
		//here how we can set student id --->id is set automatically 
        // 4. save
		
		Student saved=studentRepository.save(s);
		
        // 5. return mapToResponse(saved)
		return mapToResponse(saved);
	}

	private StudentResponseDto mapToResponse(Student s) {
	    StudentResponseDto dto = new StudentResponseDto();
	    dto.setStudentId(s.getStudentId());
	    dto.setStudentName(s.getStudentName());
	    dto.setDob(s.getDob());
	    dto.setEmail(s.getEmail());
	    dto.setDepartmentId(s.getDepartment().getDeptId());
	    dto.setDepartmentName(s.getDepartment().getDeptName());
	    return dto;
	}
	@Override
	@Transactional(readOnly = true)
	public StudentResponseDto getStudentById(Long id) {
	    Student student = studentRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
	    return mapToResponse(student);
	}
	
	
	
	@Override
	@Transactional
	public void deleteStudent(Long id) {
	    Student student = studentRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
	    studentRepository.delete(student);
	}
	
	
	@Override
	@Transactional
	public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
	    // 1. student dhundo (404)
	    Student student = studentRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

	    // 2. department dhundo (404)
	    Department dept = departmentRepository.findById(dto.getDepartmentId())
	            .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + dto.getDepartmentId()));

	    // 3. email badli hai aur kisi aur ke paas already hai? (409)
	    if (!student.getEmail().equals(dto.getEmail())
	            && studentRepository.existsByEmail(dto.getEmail())) {
	        throw new DuplicateResourceException("Student with this email already exists");
	    }

	    // 4. values update karo
	    student.setStudentName(dto.getStudentName());
	    student.setEmail(dto.getEmail());
	    student.setDob(dto.getDob());
	    student.setDepartment(dept);

	    // 5. save aur return
	    return mapToResponse(studentRepository.save(student));
	}

	@Override
	@Transactional(readOnly = true)
	public Page<StudentResponseDto> getAllStudents(int page, int size, String sortBy, String direction) {
		//check sortby is in valid whitlist 
		if(!ALLOWED_SORT_FIELDS.contains(direction)) {
			sortBy="studentId";//fallback safe
		}
	
		//do the validation of size and pagenumber
		page=Math.max(page, 0);//-ve page ,0 max 0 will be selected and for 3,0 3 will be selected 
		size=Math.min(Math.max(size, 1),100);
		
		
		Sort sort=direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending(): Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size, sort);
		 return studentRepository.findAll(pageable).map(this::mapToResponse);
	}
}
