package in.ps.jpa.Entity;

import java.util.List;
//import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
//import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Customer1 {
@Id
	private Integer cid;
	private String cname;
	private String mail;
//	@OneToMany
//	@JoinColumn(name="oid")
//	private Set<Orders> orders;
	
	@ManyToMany
	@JoinTable(name="Orders",
	joinColumns = @JoinColumn(name="cid"),
	inverseJoinColumns = @JoinColumn(name="pid")
	)
	
	private List<Product> product;

	

	
}
