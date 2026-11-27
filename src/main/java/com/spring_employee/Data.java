package com.spring_employee;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Data {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring_employee/Config.xml");
		Emp Employee = (Emp) context.getBean("Employee");
		System.out.println(Employee);
	}

}
