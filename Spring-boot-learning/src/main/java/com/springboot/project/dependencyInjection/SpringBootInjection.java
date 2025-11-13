package com.springboot.project.dependencyInjection;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
class Injection {
	
	Dependency1 Dependency1;
	
	Dependency2 Dependency2;
	
	@Autowired
	public void setDependency1(Dependency1 dependency1) {
		Dependency1 = dependency1;
	}

	public void setDependency2(Dependency2 dependency2) {
		Dependency2 = dependency2;
	}

	public String toString() {
		System.out.println("Under toString Method");
		return "Dependencies are" + Dependency1 + " " + Dependency2;
		
	}
}

@Component
class Dependency1 {
	
}


@Component
class Dependency2 {
	
}


@Configuration
@ComponentScan
public class SpringBootInjection {
	
	public static void main(String[] args) {
	
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringBootInjection.class);
		
		Arrays.stream(context.getBeanDefinitionNames())
	    .forEach(System.out::println);
		
		System.out.println(context.getBean(Injection.class));
	}

}
