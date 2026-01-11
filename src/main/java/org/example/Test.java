package org.example;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main ( String[] args ) throws Exception{
		ApplicationContext applicationContext= new ClassPathXmlApplicationContext ("Beans.xml");

		Car car=applicationContext.getBean (Car.class);
		Car car1=applicationContext.getBean (Car.class);
		KSeries kSeries = applicationContext.getBean(KSeries.class);
		car.drive ();

//		System.out.println (car.hashCode   ());
//		System.out.println (car1.hashCode ());
	}
}
