package br.com.posunipds.account.exception;

public class InvalidBalanceAccountException extends RuntimeException {
    public InvalidBalanceAccountException(String message) {
        super(message);
    }
}
