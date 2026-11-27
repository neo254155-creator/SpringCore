package com.springcore;

public class FirstSpring {
	public int id;
	public String Address;
	public String name ;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public FirstSpring(int id, String address, String name) {
		super();
		this.id = id;
		Address = address;
		this.name = name;
	}
	public FirstSpring() {
		super();
		
	}
	@Override
	public String toString() {
		return "FirstSpring [id=" + id + ", Address=" + Address + ", name=" + name + "]";
	}

}
