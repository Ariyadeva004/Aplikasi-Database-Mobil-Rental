package model;

public class Customer {

	private Integer idcust;
	private String name;
	private Integer phone;
	private Integer nik;
	private String address;
	
	public Customer(Integer idcust, String name, Integer phone, Integer nik, String address) {
		super();
		this.idcust = idcust;
		this.name = name;
		this.phone = phone;
		this.nik = nik;
		this.address = address;
	}
	
	public Integer getIdcust() {
		return idcust;
	}
	public void setIdcust(Integer idcust) {
		this.idcust = idcust;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getPhone() {
		return phone;
	}
	public void setPhone(Integer phone) {
		this.phone = phone;
	}
	public Integer getNik() {
		return nik;
	}
	public void setNik(Integer nik) {
		this.nik = nik;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}
	
	