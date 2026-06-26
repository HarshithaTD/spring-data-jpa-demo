package in.ps.jpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import in.ps.jpa.Entity.Student;
import in.ps.jpa.Entity.StudentPK;


public interface StudentDao extends JpaRepository<Student, StudentPK>{
	
	//List<Student> findByName(String name);
	
	

}
