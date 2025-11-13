package com.springboot.project.beanscopes;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
class NormalClass {
	
}

@Component
@Scope(value = "prototype")
class Prototype {
	
}

@Configuration
@ComponentScan
public class BeanScopes {
	
	public static void main(String[] args) {
	
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeanScopes.class);
		
		System.out.println(context.getBean(NormalClass.class));
		System.out.println(context.getBean(NormalClass.class));
		System.out.println(context.getBean(NormalClass.class));
		System.out.println(context.getBean(Prototype.class));
		System.out.println(context.getBean(Prototype.class));
		System.out.println(context.getBean(Prototype.class));
		
	}

}

//com.springboot.project.beanscopes.NormalClass@557caf28
//com.springboot.project.beanscopes.NormalClass@557caf28
//com.springboot.project.beanscopes.NormalClass@557caf28
//com.springboot.project.beanscopes.Prototype@408d971b
//com.springboot.project.beanscopes.Prototype@6c6cb480
//com.springboot.project.beanscopes.Prototype@3c46e67a

