package in.ps.jpa.runner;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.ps.jpa.Entity.Model;
import in.ps.jpa.Entity.Product;
import in.ps.jpa.repo.ModelDao;
import in.ps.jpa.repo.ProductDao;

@Component
public class TestRunner implements CommandLineRunner {

	
	@Autowired
	private ProductDao pdao;
	
	@Autowired
	private ModelDao mdao;
	
	
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Model m1=new Model(1, "intel");
		Model m2=new Model(2, "AMD ryzen");
		
		mdao.saveAll(Arrays.asList(m1,m2));
		
		Set<Model> s=new HashSet<>();
		s.add(m1);
		s.add(m2);
		
		Product p1=new Product(11,"ASUS", s);
		pdao.save(p1);
		
		System.out.println(p1);
	}

}
