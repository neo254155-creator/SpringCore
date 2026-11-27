package com.springcore.Const;

public class Job {
public String role;

public Job(String role) {
	
	this.role = role;
}

@Override
public String toString() {
	return "["+role+"]";
}

}
