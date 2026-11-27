
	package com.lifecycle.annotation;


	import org.springframework.context.support.ClassPathXmlApplicationContext;
	import org.springframework.context.support.AbstractApplicationContext;

	public class main {
		public static void main(String[] args) throws Exception {
			// TODO Auto-generated method stub
			AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/lifecycle/annotation/config.xml");
			ann temp=(ann) context.getBean("M3");
			System.out.println(temp);
			context.registerShutdownHook();
	}
	}


