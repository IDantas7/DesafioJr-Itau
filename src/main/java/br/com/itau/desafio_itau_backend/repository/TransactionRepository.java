package br.com.itau.desafio_itau_backend.repository;

import br.com.itau.desafio_itau_backend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> { }
