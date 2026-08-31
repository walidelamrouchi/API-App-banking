package com.banking.banking_app.services;

import com.banking.banking_app.models.AccountBanking;
import com.banking.banking_app.models.CardBanking;
import com.banking.banking_app.models.Client;
import com.banking.banking_app.repository.AccountBankingRepo;
import com.banking.banking_app.repository.ClientRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AccountBankingService {

    private final AccountBankingRepo accountBankingRepo;
    private final ClientRepo clientRepo;


    public AccountBankingService(AccountBankingRepo accountBankingRepo , ClientRepo clientRepo ) {
        this.accountBankingRepo = accountBankingRepo;
        this.clientRepo = clientRepo;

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
        Client client = clientRepo.findById(accountBanking.getClient().getId()).orElseThrow(() -> new ResourceAccessException("client not found"));
        accountBanking.setClient(client);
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

