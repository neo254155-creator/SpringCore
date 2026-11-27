package com.springcore.Const;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/Const/ref.xml");
		construct temp=(construct)context.getBean("Name");
		System.out.println(temp);
		temp.show();
	}
}
