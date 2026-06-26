package in.ps.jpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import in.ps.jpa.Entity.Student;


public interface StudentDao extends JpaRepository<Student, Integer>{
	
	List<Student> findByName(String name);
	
	

}
