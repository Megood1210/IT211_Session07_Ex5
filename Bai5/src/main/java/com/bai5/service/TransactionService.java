package com.bai5.service;

import com.bai5.dto.TransactionRequest;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public String performTransaction(TransactionRequest request) {
        return "Chuyển tiền thành công tới ví " + request.getWalletAddress();
    }
}