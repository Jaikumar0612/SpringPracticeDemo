package com.example.practice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//@SpringBootApplication
public class PracticeApplication {

	public static void main(String[] args) {
//		ConfigurableApplicationContext context=SpringApplication.run(PracticeApplication.class, args);
		ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
		Alien obj =(Alien) context.getBean("alien");
		obj.code();
	}

}
