package in.ps.jpa.Entity;



import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Car {
	@Id
	//@GeneratedValue(strategy=GenerationType.AUTO)
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
	@GeneratedValue(strategy=GenerationType.TABLE)
	private Integer cid;
	private String brand;
	private String model;
	private Double price;
	
	@CreationTimestamp
	@Column(name="createdDate", updatable=false)
	private LocalDate createdDate;
	
	@UpdateTimestamp
	@Column(name="modifiedDate", insertable=false)
	private LocalDate modifiedDate;
}
