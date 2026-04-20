package com.toc.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.toc.entitys.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
	
	Optional<Customer> findByPanNumber(String panNumber);

	boolean existsByPanNumber(String panNumber);

}
