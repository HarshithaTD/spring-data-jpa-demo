package in.ps.jpa;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import in.ps.jpa.Entity.Car;

import in.ps.jpa.repo.CarDao;


@SpringBootApplication
public class JpaCarApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(JpaCarApplication.class, args);
		CarDao cdao=context.getBean(CarDao.class);
//		
//		Car c1= new Car(1,"BMW","s1",150000.0);
//	    Car c2= new Car(2,"Tata","s2",200000.0);
//	    Car c3= new Car(3,"Ferorri","s3",170000.0);
//	    Car c4= new Car(4,"Suzuki","s4",180000.0);
//	    Car c5= new Car(5,"Lamborgini","s5",140000.0);
//	    
	    
	   // cdao.saveAll(Arrays.asList(c1,c2,c3,c4,c5));
	    
//	    Sort s=Sort.by("brand").ascending();
//		List<Car> e=cdao.findAll(s);
//		e.forEach(System.out::println);
	    
//	    int user =1;
//		Pageable p=PageRequest.of(user-1, 2);
//		Page pList=cdao.findAll(p);
//		pList.forEach(System.out::println);
	    
	    Car c=new Car();
	   // c.setCid(1);
	    c.setBrand("BMW");
	    c.setModel("s1");
	    c.setPrice(150000.0);
	    cdao.save(c);
	    
	}

}
