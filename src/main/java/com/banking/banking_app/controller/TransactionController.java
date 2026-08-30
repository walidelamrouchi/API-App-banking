package com.banking.banking_app.controller;


import com.banking.banking_app.DTO.DailyTransactionStats;
import com.banking.banking_app.models.Transaction;
import com.banking.banking_app.services.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//@CrossOrigin(origins = "http://localhost:3000/")
@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
    @PostMapping
    public ResponseEntity<Transaction> creatTransaction(@RequestBody Transaction transaction){
        return new ResponseEntity<>(transactionService.creatTransaction(transaction), HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions(){
        return new ResponseEntity<>(transactionService.getAllTransactions() , HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        return  new ResponseEntity<>(transactionService.getTransactionById(id) , HttpStatus.OK);
    }
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactionsByAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(transactionService.getTransactionsByAccountId(accountId));
    }
    @GetMapping("/stats/daily")
    public ResponseEntity<List<DailyTransactionStats>> getDailyStats(
            @RequestParam(defaultValue = "9") int days) {
        return ResponseEntity.ok(transactionService.getDailyStats(days));
    }

}
