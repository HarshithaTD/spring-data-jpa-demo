package in.ps.jpa.Entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity

@Data

public class Student {

	
	private String name;
	
	private String password;
	@EmbeddedId
	private StudentPK pk;
}
