package com.springboot.project.LazyInitialization;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;


@Component
class ClassA {
	
}

@Component
@Lazy
class ClassB {
	
	private ClassA classA;
	public ClassB(ClassA classA) {
		System.out.println("ClassB Initialised"); // This will be printed first and then the main method because beans are created at the time of initialization in IOC.
		this.classA = classA;
	}
	
	public void dosomething() {
		System.out.println("Do something here");
	}
}

@ComponentScan
@Configuration
public class ImplementationofLazyInitialization {
	
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ImplementationofLazyInitialization.class);
		
		System.out.println("Created Appication Context");
		
		context.getBean(ClassB.class).dosomething();
	}
}

//Without @Lazy the output is 
//ClassB Initialised
//Created Appication Context
//Do something here


//With @Lazy the output is
//Created Appication Context
//ClassB Initialised
//Do something here

