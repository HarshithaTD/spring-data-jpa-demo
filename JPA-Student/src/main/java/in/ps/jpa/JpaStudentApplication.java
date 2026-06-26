package in.ps.jpa;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ps.jpa.Entity.Student;
import in.ps.jpa.Entity.StudentPK;
import in.ps.jpa.repo.StudentDao;
@SpringBootApplication
public class JpaStudentApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(JpaStudentApplication.class, args);
		StudentDao sdao=context.getBean(StudentDao.class);
		
		StudentPK pk=new StudentPK();
		pk.setId(1);
		pk.setMail("harshi@gmail.com");
		Student s1=new Student();
		s1.setPk(pk);
		s1.setName("Harshitha");
	s1.setPassword("H123");
		
	sdao.save(s1);
	 Optional<Student> s2=sdao.findById(pk);
	System.out.println(s2.get());
		
	}

}
