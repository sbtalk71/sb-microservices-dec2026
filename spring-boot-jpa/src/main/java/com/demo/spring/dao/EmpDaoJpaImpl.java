package com.demo.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.demo.spring.entities.Emp;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

@Repository
public class EmpDaoJpaImpl implements EmpDao {

	private EntityManager entityManager;

	public EmpDaoJpaImpl(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	public Optional<Emp> findById(Integer id) {
		Emp e = entityManager.find(Emp.class, id);
		if (e == null) {
			return Optional.empty();
		} else {

			return Optional.of(e);
		}
	}

	@Override
	public List<Emp> findAll() {
		Query query=entityManager.createQuery("select e from Emp e where city=?1");
		query.setParameter(1, "Hyderabad");
		List<Emp> empList=query.getResultList();
		return empList;
	}

	@Override
	@Transactional()
	public void save(Emp e) {
		if (findById(e.getEmpNo()).isPresent()) {
			throw new RuntimeException("Emp Exists");
		} else {
			entityManager.persist(e);
		}

	}

	@Override
	@Transactional
	public void update(Emp e) {
		if (findById(e.getEmpNo()).isEmpty()) {
			throw new RuntimeException("Emp does not Exist");
		} else {
			entityManager.persist(e);
		}

	}

	@Override
	@Transactional
	public void delete(Integer id) {
		Optional<Emp> empOp = findById(id);
		if (empOp.isPresent()) {
			Emp e = empOp.get();
			entityManager.remove(e);

		} else {

			throw new RuntimeException("Emp does not Exist");
		}

	}

}
