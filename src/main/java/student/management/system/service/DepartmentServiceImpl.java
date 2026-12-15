package student.management.system.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import student.management.system.dto.DepartmentRequestDto;
import student.management.system.dto.DepartmentResponseDto;
import student.management.system.entity.Department;
import student.management.system.exception.DuplicateResourceException;
import student.management.system.exception.ResourceNotFoundException;
import student.management.system.repository.DepartmentRepository;
import student.management.system.repository.StudentRepository;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    @Override
    @Transactional
    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {
        if (departmentRepository.existsByDeptName(dto.getDeptName())) {
            throw new DuplicateResourceException("Department already exists with name: " + dto.getDeptName());
        }
        Department dept = new Department();
        dept.setDeptName(dto.getDeptName());
        return mapToResponse(departmentRepository.save(dept));
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponseDto getDepartmentById(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return mapToResponse(dept);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponseDto> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));

        // naam badla hai aur kisi aur department ke paas already hai? (409)
        if (!dept.getDeptName().equals(dto.getDeptName())
                && departmentRepository.existsByDeptName(dto.getDeptName())) {
            throw new DuplicateResourceException("Department already exists with name: " + dto.getDeptName());
        }

        dept.setDeptName(dto.getDeptName());
        return mapToResponse(departmentRepository.save(dept));
    }

    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));

        // department mein students hain to delete nahi karna (409)
        if (studentRepository.existsByDepartmentDeptId(id)) {
            throw new DuplicateResourceException("Cannot delete department: students are assigned to it");
        }

        departmentRepository.delete(dept);
    }

    private DepartmentResponseDto mapToResponse(Department d) {
        DepartmentResponseDto dto = new DepartmentResponseDto();
        dto.setDeptId(d.getDeptId());
        dto.setDeptName(d.getDeptName());
        return dto;
    }
}