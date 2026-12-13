package br.com.posunipds.account.model;

import br.com.posunipds.account.Account;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_number")
    private Integer number;
    @Column(name = "timestamp")
    private LocalDateTime timestamp;
    @Column(name = "amount")
    private Double amount;
    @ManyToOne
    @JoinColumn(name = "debit_account_number")
    private Account debitAccount;
    @ManyToOne
    @JoinColumn(name = "credit_account_number")
    private Account creditAccount;

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Account getDebitAccount() {
        return debitAccount;
    }

    public void setDebitAccount(Account account) {
        this.debitAccount = account;
    }

    public Account getCreditAccount() {
        return creditAccount;
    }

    public void setCreditAccount(Account creditAccount) {
        this.creditAccount = creditAccount;
    }
}
