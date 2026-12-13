package br.com.posunipds.account.service.Impl;

import br.com.posunipds.account.Account;
import br.com.posunipds.account.dto.TransferDTO;
import br.com.posunipds.account.exception.InvalidAccountException;
import br.com.posunipds.account.model.Transaction;
import br.com.posunipds.account.repository.AccountRepository;
import br.com.posunipds.account.repository.TransactionRepository;
import br.com.posunipds.account.service.ITransferService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransferServiceImpl implements ITransferService {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    public TransferServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public Transaction transferValues(TransferDTO transferDTO) {
        Account src = accountRepository.findById(transferDTO.debitAccountNumber()).orElseThrow(() -> new InvalidAccountException("Account #"+transferDTO.debitAccountNumber()+" - does not exists"));
        Account dst = accountRepository.findById(transferDTO.creditAccountNumber()).orElseThrow(() -> new InvalidAccountException("Account #"+transferDTO.creditAccountNumber()+" - does not exists"));

        dst.setBalance(dst.getBalance() + transferDTO.amount());
        accountRepository.save(dst);

        src.setBalance(src.getBalance() - transferDTO.amount());
        accountRepository.save(src);

        Transaction transaction = new Transaction();

        transaction.setCreditAccount(src);
        transaction.setDebitAccount(dst);
        transaction.setAmount(transferDTO.amount());
        transaction.setTimestamp(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }
}
