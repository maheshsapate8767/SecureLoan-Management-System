package com.toc.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toc.entitys.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	
	Optional<Transaction> findByTransactionRf(String TransactionRf);

}
