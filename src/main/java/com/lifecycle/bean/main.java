package com.lifecycle.bean;


import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class main {
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/lifecycle/bean/config.xml");
		meth1 temp=(meth1) context.getBean("M1");
		System.out.println(temp);
		context.registerShutdownHook();
}
}
