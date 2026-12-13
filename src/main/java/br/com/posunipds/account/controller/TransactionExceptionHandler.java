package br.com.posunipds.account.controller;

import br.com.posunipds.account.dto.ErrorDTO;
import br.com.posunipds.account.exception.InvalidAccountException;
import br.com.posunipds.account.exception.InvalidBalanceAccountException;
import jakarta.transaction.InvalidTransactionException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TransactionExceptionHandler {
    @ExceptionHandler(InvalidAccountException.class)
    public ResponseEntity<ErrorDTO> handleInvalidAccountException(InvalidAccountException ex) {
      return ResponseEntity.status(404).body(new ErrorDTO(ex.getMessage()));
    }

    @ExceptionHandler(InvalidTransactionException.class)
    public ResponseEntity<ErrorDTO> handleInvalidTransactionException(InvalidTransactionException ex) {
      return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
    }

    @ExceptionHandler(InvalidBalanceAccountException.class)
    public ResponseEntity<ErrorDTO> handleInvalidBalanceAccountException(InvalidTransactionException ex) {
      return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
    }
}
