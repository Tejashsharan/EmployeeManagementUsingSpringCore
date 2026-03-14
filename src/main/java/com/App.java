package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context = new AnnotationConfigApplicationContext(DataBaseConnection.class);
    	EmployeeDataBaseOperations connections = context.getBean(EmployeeDataBaseOperations.class);
//    	System.out.println(connections);
    	connections.insertEmployeeDetails();
    }
}
