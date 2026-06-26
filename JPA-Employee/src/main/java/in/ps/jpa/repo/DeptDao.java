package in.ps.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ps.jpa.Entity.Dept;

public interface DeptDao extends JpaRepository<Dept, Integer> {

}
