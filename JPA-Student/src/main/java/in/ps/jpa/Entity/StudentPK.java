package in.ps.jpa.Entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class StudentPK {
	private Integer id;
	private String mail;
}
