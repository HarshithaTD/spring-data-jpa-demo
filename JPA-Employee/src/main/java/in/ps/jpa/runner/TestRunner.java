package in.ps.jpa.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.ps.jpa.Entity.Dept;
import in.ps.jpa.Entity.Emp;
import in.ps.jpa.repo.DeptDao;
import in.ps.jpa.repo.EmpDao;
import jakarta.transaction.Transactional;


@Component
public class TestRunner implements CommandLineRunner{

	@Autowired
	private DeptDao ddao;
	
	@Autowired
	private EmpDao edao;
	
	@Transactional
	@Override
	public void run(String... args) throws Exception {
		
		Dept d1=new Dept(100,"IT");
		Dept d2=new Dept(200,"sales");
		
		ddao.saveAll(Arrays.asList(d1,d2));
		
		Emp e1=new Emp(1,"Ramesh","developer",d1);
		Emp e2=new Emp(2,"Suesh","Sales Manager",d2);
		Emp e3=new Emp(3,"Mahesh","tester",d1);
		
		edao.saveAll(Arrays.asList(e1,e2,e3));
		 
		edao.findAll().forEach(System.out::println);
		
		
	}

}
