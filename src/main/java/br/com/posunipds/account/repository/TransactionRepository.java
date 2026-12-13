package br.com.posunipds.account.repository;

import br.com.posunipds.account.model.Transaction;
import org.springframework.data.repository.ListCrudRepository;

public interface TransactionRepository extends ListCrudRepository<Transaction, Integer> {
}
