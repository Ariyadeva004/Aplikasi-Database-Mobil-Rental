package model;

import java.sql.Date;
import java.time.LocalDate;

public class Rental {

	private String idmobil;
	private String idcust;
	private LocalDate rentaldate;
	private String status;
	private Double price;
	
	public Rental(String idmobil, String idcust, LocalDate rentaldate, String status, Double price) {
		super();
		this.idmobil = idmobil;
		this.idcust = idcust;
		this.rentaldate = rentaldate;
		this.status = status;
		this.price = price;
	}

	public String getIdmobil() {
		return idmobil;
	}

	public void setIdmobil(String idmobil) {
		this.idmobil = idmobil;
	}

	public String getIdcust() {
		return idcust;
	}

	public void setIdcust(String idcust) {
		this.idcust = idcust;
	}

	public LocalDate getRentaldate() {
		return rentaldate;
	}

	public void setRentaldate(LocalDate rentaldate) {
		this.rentaldate = rentaldate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	
	
	
}
