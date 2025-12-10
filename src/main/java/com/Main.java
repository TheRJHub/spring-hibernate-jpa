package com;

import javax.persistence.EntityManager;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
public static void main(String[] args) {
	AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
//	EntityManager emp = ac.getBean(EntityManager.class);
//	System.out.println(emp);
	EmployeeDao e= ac.getBean(EmployeeDao.class);
	
    Employee emp = new Employee();
    emp.setId(3);
    emp.setName("D.K.Rajat");
    e.insert(emp);
}
}
