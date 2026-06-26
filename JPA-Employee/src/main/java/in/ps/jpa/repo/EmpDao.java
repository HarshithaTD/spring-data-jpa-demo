package in.ps.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ps.jpa.Entity.Emp;



public interface EmpDao extends JpaRepository<Emp, Integer>{

}
