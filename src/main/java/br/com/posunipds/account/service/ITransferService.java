package br.com.posunipds.account.service;

import br.com.posunipds.account.dto.TransferDTO;
import br.com.posunipds.account.model.Transaction;

public interface ITransferService {
    Transaction transferValues(TransferDTO transferDTO);
}
