package BusinessCalculatorService;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class CalculatorApplication {
	
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(CalculatorApplication.class);
		
		System.out.print(context.getBean(BusinessCalculationService.class).findMax());
	}
	
}
