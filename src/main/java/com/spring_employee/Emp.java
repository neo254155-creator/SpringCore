package com.spring_employee;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Emp {

    private int id;
    private List<String> address;
    private Set<Integer> phNo;
    private Map<String, String> skills;
    private Properties property;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getAddress() {
        return address;
    }

    public void setAddress(List<String> address) {
        this.address = address;
    }

    public Set<Integer> getPhNo() {
        return phNo;
    }

    

	public void setPhNo(Set<Integer> phNo) {
        this.phNo = phNo;
    }

    public Map<String, String> getSkills() {
        return skills;
    }

    public void setSkills(Map<String, String> skills) {
        this.skills = skills;
    }

    public Properties getProperty() {
        return property;
    }

    public void setProperty(Properties property) {
        this.property = property;
    }

    @Override
    public String toString() {
        return "Emp [id=" + id + ", address=" + address + ", phNo=" + phNo + ", skills=" + skills + ", property="
                + property + "]";
    }

    public Emp(int id, List<String> address, Set<Integer> phNo, Map<String, String> skills, Properties property) {
		super();
		this.id = id;
		this.address = address;
		this.phNo = phNo;
		this.skills = skills;
		this.property = property;
	}

	public Emp() {
		super();
	
	}
}
