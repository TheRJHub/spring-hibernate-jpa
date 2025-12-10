package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDao {
	@Autowired
	EntityManager em;

	public void insert(Employee e) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(e);
		et.commit();
	}
	
	public Employee find(int id) {
		return em.find(Employee.class, id);
	}
	
	
	public void delete(int id) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		Employee e=em.find(Employee.class,id);
        if (e!= null) {
            em.remove(e);
        }
        et.commit();
	}
	
    public void update(Employee e) {
        EntityTransaction et=em.getTransaction();
        et.begin();
        em.merge(e);
        et.commit();
    }
}
