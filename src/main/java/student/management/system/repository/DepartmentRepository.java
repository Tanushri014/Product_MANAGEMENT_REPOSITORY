package student.management.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import student.management.system.entity.Department;


public interface DepartmentRepository extends JpaRepository<Department, Long>{
	boolean existsByDeptName(String deptName);
	boolean existsByDepartmentDeptId(Long deptId);
}
