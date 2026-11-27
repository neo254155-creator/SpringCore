package com.springcore.Ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/Ref/Ref.xml");
		
		A ref=(A) context.getBean("refA");
		System.out.println(ref);
		
}
}
