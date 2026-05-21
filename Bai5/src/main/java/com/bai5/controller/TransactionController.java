package com.bai5.controller;

import com.bai5.dto.TransactionRequest;
import com.bai5.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public String transfer(@RequestBody TransactionRequest request) {
        return transactionService.performTransaction(request);
    }
}