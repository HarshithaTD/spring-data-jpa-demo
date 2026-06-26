package in.ps.jpa.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity

@Data
public class Student {
	@Id
	private Integer id;
	private String name;
	private String mail;
	private String password;
}
