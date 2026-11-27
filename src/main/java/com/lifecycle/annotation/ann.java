package com.lifecycle.annotation;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
public class ann {
	public String name;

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
	public int value ;

	@Override
	public String toString() {
		return " [name=" + name + ", value=" + value + "]";
	}
@PostConstruct
public void created()
{
	System.out.println("bean is created");
}
@PreDestroy
public void destroy() {
	System.out.println("time to say goodbye");
}
}