package com.flipkart.profilelogin.repository;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.flipkart.profilelogin.entity.UserEntity;

import org.hibernate.Session;

@Repository
public class UserDao {

	@Autowired
	SessionFactory sessionFactory;

	public Integer saveProfile(UserEntity userEntity) {

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		Integer reponse = (Integer) session.save(userEntity);

		transaction.commit();

		return reponse;
	}
	
}
