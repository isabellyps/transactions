package br.com.posunipds.account.controller;

import br.com.posunipds.account.dto.TransferDTO;
import br.com.posunipds.account.model.Transaction;
import br.com.posunipds.account.service.ITransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {
    private final ITransferService transferService;

    public TransferController(ITransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transferValue(@RequestBody TransferDTO dto) {
        return ResponseEntity.status(201).body(transferService.transferValues(dto));
    }
}
