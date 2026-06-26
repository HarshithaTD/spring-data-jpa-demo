package in.ps.jpa.Entity;

import java.util.List;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
	@Id
	private Integer pid;
	private String pname;
	private Double price;
	
//	@OneToMany
//	@JoinColumn(name="cid")
//	private Set<Orders> orders;
	
	@ManyToMany(mappedBy="product")
	private List<Customer1> customer;
}
