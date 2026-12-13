package br.com.posunipds.account.repository;

import br.com.posunipds.account.Account;
import org.springframework.data.repository.ListCrudRepository;

public interface AccountRepository extends ListCrudRepository<Account, Integer> {
}
