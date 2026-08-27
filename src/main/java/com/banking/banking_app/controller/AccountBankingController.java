package com.banking.banking_app.controller;

import com.banking.banking_app.models.AccountBanking;
import com.banking.banking_app.services.AccountBankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = "http://localhost:3000/")
@RestController
@RequestMapping("/api/v1/accounts")
public class AccountBankingController {

    private final AccountBankingService accountBankingService;

    public AccountBankingController(AccountBankingService accountBankingService) {
        this.accountBankingService = accountBankingService;
    }

    @GetMapping
    public ResponseEntity<List<AccountBanking>> getAllAccounts() {
        return ResponseEntity.ok(accountBankingService.getAllAccounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountBanking> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok(accountBankingService.getAccountById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<AccountBanking>> searchAccounts(@RequestParam String keyword) {
        return ResponseEntity.ok(accountBankingService.searchAccounts(keyword));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<AccountBanking>> getAccountsByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(accountBankingService.getAccountsByClientId(clientId));
    }

    @PostMapping
    public ResponseEntity<AccountBanking> createAccount(@RequestBody AccountBanking accountBanking) {
        return new ResponseEntity<>(accountBankingService.createAccount(accountBanking), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountBanking> updateAccount(@PathVariable Long id, @RequestBody AccountBanking accountBanking) {
        return ResponseEntity.ok(accountBankingService.updateAccount(id, accountBanking));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        accountBankingService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }
}

