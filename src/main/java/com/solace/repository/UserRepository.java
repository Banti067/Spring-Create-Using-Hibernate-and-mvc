package com.solace.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.solace.entity.UserEntity;

@Repository
public class UserRepository {
	
	@Autowired
	SessionFactory sessionFactory;
	
	public Integer saveUser(UserEntity userEntity) {
		System.out.println("UserRepository.saveUser()............ START");
		Session session  = sessionFactory.openSession();
		Transaction txn = session.beginTransaction();
		Integer response = (Integer)session.save(userEntity);
		
		txn.commit();
		System.out.println("UserRepository.saveUser()............ END");
		return response;
	}

}
