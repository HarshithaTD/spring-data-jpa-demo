package in.ps.jpa;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import in.ps.jpa.Entity.Student;
import in.ps.jpa.repo.StudentDao;
@SpringBootApplication
public class JpaApp1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(JpaApp1Application.class, args);
		StudentDao sdao=context.getBean(StudentDao.class);
		System.out.println(sdao.getClass().getName());
		
//		Student s1=new Student();
//		s1.setId(1);
//		s1.setName("Harshitha");
//		s1.setMail("harshi@gmail.com");
//		s1.setPassword("H123");
//		
//		sdao.save(s1);
//		Student s2=new Student();
//		s2.setId(2);
//		s2.setName("pushpa");
//		s2.setMail("puspa@gmail.com");
//		s2.setPassword("p123");
//		
//		Student s3=new Student();
//		s3.setId(3);
//		s3.setName("pavitra");
//		s3.setMail("pavitra@gmail.com");
//		s3.setPassword("pa123");
//		
//		List<Student> sList=Arrays.asList(s2,s3);
//		sdao.saveAll(sList);
//		
//		System.out.println(sdao.count());
//		
//		
//		boolean res=sdao.existsById(3);
//		System.out.println(res);
//		
//		Optional<Student> s=sdao.findById(1);
//		System.out.println(s.get());
//		
//		ArrayList<Student> sList1=(ArrayList<Student>)sdao.findAllById(Arrays.asList(2,3));
//		
//		for(Student s12:sList1) {
//			System.out.println(s12);
//		}
//		
//		
//		ArrayList<Student> sListall=(ArrayList<Student>)sdao.findAll();
//		
//		for(Student all:sListall) {
//			System.out.println(all);
		
//		}
		
		
				
				
				//save(Entity e) - To save/update the record inside the table.(SELECT INSERT/UPDATE)
				
				
				//saveAll(Iterable<Entity>) - to save /update multiple records insert/update
				
				//Integer count()->to display the number of rows in the table
				
				
				//boolean existsById(ID)->to check the data available or not
				
				//Optional<Entity> findById(ID)->to retrieve the data based on id
				
				//Iterable<Entity> findAllById(Iterable<Integer> ID)->To retrieve multiple data based on id
				
				
				//Iterable<Entity> findAll()->To retrieve all the data
						
						
				
				//delete(Entity)->To delete the record based on entity object.
//				Optional<Student> sd=sdao.findById(2);
//				Student s5=sd.get();
//				sdao.delete(s5);
				
				//deleteById(ID)->delete the record based on id
//				sdao.deleteById(3);
				
				//deleteAllById(Iterable<Integer>ID) ->To delete multiple records.
//				sdao.deleteAllById(Arrays.asList(1,2,3));
				
				//deleteAll(Iterable<Entity>) ->To delete multiple records
//				ArrayList<Student> sList3 =(ArrayList<Student>) sdao.findAllById(Arrays.asList(1,2,3));
//				 sdao.deleteAll(sList3);
//				
				//delteAll() -> To delte all records from the table.
//				sdao.deleteAll();
			
		
//			List<Student> p1=sdao.findByName("pushpa");
//			p1.forEach(System.out::println);
//			
/*
 * List<Student> findAll();
 * List<Entity> findAll(Sort s);
 * Page<Entity> findAll(Pageable p);
 * 
 * 
 * PagaRequest.of(page_numnber, page_size);
 * page_number:the sequence number of page.
 * page_size: The number of objects to be display per page.
 * 
 */
			
//			int user =1;
//			Pageable p=PageRequest.of(user-1, 2);
//			Page pList=sdao.findAll(p);
//			pList.forEach(System.out::println);
				
		
			Student s1=new Student();
			s1.setId(1);
			s1.setName("Harshitha");
//			s1.setMail("harshi@gmail.com");
//			s1.setPassword("H123");
			
			Example<Student> exp=Example.of(s1);
			List<Student> eList=sdao.findAll(exp);
			eList.forEach(System.out::println);
					
					
			
	}

}
