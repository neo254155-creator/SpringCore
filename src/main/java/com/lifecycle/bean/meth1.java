package com.lifecycle.bean;

public class meth1 {
	public String name;
public int value ;

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getValue() {
	return value;
}

public void setValue(int value) {
	this.value = value;
}
@Override
public String toString() {
	return "meth1 [name=" + name + ", value=" + value + "]";
}


public void init () {
	System.out.println("HEY HOW ARE YOU");
	
}
public void destroy() {
	System.out.println("time to get destroyed");
}
}


