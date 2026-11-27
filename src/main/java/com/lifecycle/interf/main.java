package com.lifecycle.interf;


import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class main {
	public static void main(String[] args) throws Exception {
		
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/lifecycle/interf/config.xml");
		inter temp=(inter) context.getBean("M2");
		System.out.println(temp);
		context.registerShutdownHook();
}
}

