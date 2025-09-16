package id.ac.binus.problems.satu;

/*
 * 
 * Smell code			: deficient encapsulation
 * potential cause(s)	: karena sudah ada getter setter tetapi access modifier masih public sehingga data kurang aman
 * solution(s)			: mengubah access modifier
 * 
 * Smell code 			: Leaky encapsulation
 * Reason				: karena method viewAllData() mengakses field tidak langsung melalui getter
 * solution				: menggunakan getter masing2 atribut
 * 
 * Smell Code 			: Multifaceted Abstraction 
 * Reason 				: karena sudah ada construtor using fields tetapi masih ada setter
 * solution 			: pilih salah satu antara constructor atau setter dihapus
 */

public class Person {
	public String code;
	public String name;
	public String address;
	public String phone;
	public String email;
	
	public Person(String code, String name, String address, String phone, String email) {
		super();
		this.code = code;
		this.name = name;
		this.address = address;
		this.phone = phone;
		this.email = email;
	}
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void viewAllData() {
		System.out.println("Code : " + this.code);
		System.out.println("Name : " + this.name);
		System.out.println("Address : " + this.address);
		System.out.println("Phone : " + this.phone);
		System.out.println("Email : " + this.email);
	}
}
