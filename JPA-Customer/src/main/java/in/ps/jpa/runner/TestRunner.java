package in.ps.jpa.runner;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import in.ps.jpa.Entity.Customer1;
import in.ps.jpa.Entity.Product;
import in.ps.jpa.repo.Customer1Dao;
import in.ps.jpa.repo.ProductDao;

@Component
public class TestRunner implements CommandLineRunner{

	@Autowired
	private Customer1Dao cdao;
	
	@Autowired
	private ProductDao pdao;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		Customer1 c1 =new Customer1();
		c1.setCid(1);
		c1.setCname("Pavithra");
		c1.setMail("pavithra@gmail.com");
		
		Customer1 c2 =new Customer1();
		c2.setCid(2);
		c2.setCname("Kanak");
		c2.setMail("kanak@gmail.com");
		
		
		Product p1=new Product();
		p1.setPid(10);
		p1.setPname("Phone");
		p1.setPrice(10000.00);
		
		Product p2=new Product();
		p2.setPid(20);
		p2.setPname("watch");
		p2.setPrice(20000.00);
		
		pdao.saveAll(Arrays.asList(p1,p2));
		
		List<Product> products=Arrays.asList(p1,p2);
		c1.setProduct(products);
		cdao.saveAll(Arrays.asList(c1,c2));
		
		
		
	}

}
