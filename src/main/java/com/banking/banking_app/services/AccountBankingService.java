package com.banking.banking_app.services;

import com.banking.banking_app.models.AccountBanking;
import com.banking.banking_app.models.CardBanking;
import com.banking.banking_app.repository.AccountBankingRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AccountBankingService {

    private final AccountBankingRepo accountBankingRepo;


    public AccountBankingService(AccountBankingRepo accountBankingRepo ) {
        this.accountBankingRepo = accountBankingRepo;
    }

    public List<AccountBanking> getAllAccounts() {
        return accountBankingRepo.findAll();
    }

    public AccountBanking getAccountById(Long id) {
        return accountBankingRepo.findById(id)
                .orElse(null);
    }
    public List<AccountBanking> getAccountsByClientId(Long id){
        return  accountBankingRepo.findByClientId(id);
    }

    public AccountBanking createAccount(AccountBanking accountBanking) {
        return accountBankingRepo.save(accountBanking);
    }

    public AccountBanking updateAccount(Long id , AccountBanking accountBanking ) {
        AccountBanking accountBanking1 = getAccountById(id);
        accountBanking1.setCurrency(accountBanking.getCurrency());
        accountBanking1.setIsActive(accountBanking.getIsActive());
        accountBanking1.setType(accountBanking.getType());
        return  accountBankingRepo.save(accountBanking1);
    }

    public void deleteAccount(Long id) {
        accountBankingRepo.deleteById(id);
    }

    public List<AccountBanking> searchAccounts(String keyword) {
        return accountBankingRepo.searchAccountBanking(keyword);
    }

}

