package com.portal.dao;

import com.portal.entity.User;
import com.portal.util.JPAUtil;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class UserDAOImpl implements UserDAO {

	@Override
	public User save(User user) {

		EntityManager em = JPAUtil.getEntityManager();
		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			em.persist(user);
			tx.commit();
			return user;
		} catch (Exception e) {
			if (tx.isActive()) {
				tx.rollback();
			}
			throw new RuntimeException("Failed to save user.", e);
		} finally {
			em.close();
		}
	}

	@Override
	public User update(User user) {

		EntityManager em = JPAUtil.getEntityManager();
		EntityTransaction tx = em.getTransaction();

		try {
			tx.begin();
			User updatedUser = em.merge(user);
			tx.commit();
			return updatedUser;
		} catch (Exception e) {
			if (tx.isActive()) {
				tx.rollback();
			}
			throw new RuntimeException("Failed to update user.", e);
		} finally {
			em.close();
		}
	}

	@Override
	public boolean delete(Long id) {

		EntityManager em = JPAUtil.getEntityManager();
		EntityTransaction tx = em.getTransaction();

		try {
			User user = em.find(User.class, id);

			if (user == null) {
				return false;
			}

			tx.begin();
			em.remove(user);
			tx.commit();

			return true;

		} catch (Exception e) {

			if (tx.isActive()) {
				tx.rollback();
			}

			throw new RuntimeException("Failed to delete user.", e);

		} finally {
			em.close();
		}
	}

	@Override
	public Optional<User> findById(Long id) {

		EntityManager em = JPAUtil.getEntityManager();

		try {
			return Optional.ofNullable(em.find(User.class, id));
		} finally {
			em.close();
		}
	}

	@Override
	public Optional<User> findByEmail(String email) {

		EntityManager em = JPAUtil.getEntityManager();

		try {

			List<User> users = em.createQuery("FROM User WHERE email = :email", User.class).setParameter("email", email)
					.getResultList();

			return users.stream().findFirst();

		} finally {
			em.close();
		}
	}

	@Override
	public List<User> findAll() {

		EntityManager em = JPAUtil.getEntityManager();

		try {

			return em.createQuery("FROM User ORDER BY id DESC", User.class).getResultList();

		} finally {
			em.close();
		}
	}

	@Override
	public List<User> search(String keyword) {

		EntityManager em = JPAUtil.getEntityManager();

		try {

			return em.createQuery("FROM User\r\n" + "					WHERE lower(firstName) LIKE lower(:keyword)\r\n"
					+ "					   OR lower(lastName) LIKE lower(:keyword)\r\n"
					+ "					   OR lower(email) LIKE lower(:keyword)\r\n"
					+ "					ORDER BY id DESC"

					, User.class).setParameter("keyword", "%" + keyword + "%").getResultList();

		} finally {
			em.close();
		}
	}

	@Override
	public boolean existsByEmail(String email) {

		EntityManager em = JPAUtil.getEntityManager();

		try {

			Long count = em.createQuery("SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class)
					.setParameter("email", email).getSingleResult();

			return count > 0;

		} finally {
			em.close();
		}
	}
}