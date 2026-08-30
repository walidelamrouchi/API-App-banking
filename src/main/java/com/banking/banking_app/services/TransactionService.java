package com.banking.banking_app.services;

import com.banking.banking_app.DTO.DailyTransactionStats;
import com.banking.banking_app.models.AccountBanking;
import com.banking.banking_app.models.Transaction;
import com.banking.banking_app.repository.AccountBankingRepo;
import com.banking.banking_app.repository.TransactionRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {
    private  final AccountBankingRepo accountRepo;
    private final TransactionRepo transactionRepo;


    public TransactionService(AccountBankingRepo accountRepo,TransactionRepo transactionRepo ) {
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;

    }
    public void depot(AccountBanking accountDes , BigDecimal amount){
        BigDecimal solde = accountDes.getSold();
        solde = solde.add(amount);
        accountDes.setSold(solde);
    }
    public void retrait(AccountBanking accountDes , BigDecimal amount){

        BigDecimal solde = accountDes.getSold();
        if ( solde.compareTo(amount) < 0){
            throw new RuntimeException("solde insuffisant ");
        }
        solde = solde.subtract(amount);
        accountDes.setSold(solde);
    }
    public void virement(AccountBanking accountDes , AccountBanking accountSrc , BigDecimal ammount){
        BigDecimal soldeSrc = accountSrc.getSold();
        BigDecimal soldeDes = accountDes.getSold();
        if (soldeSrc.compareTo(ammount)< 0 ){
            throw new RuntimeException("solde insuffisant");
        }
        accountDes.setSold(soldeDes.add(ammount));
        accountSrc.setSold(soldeSrc.subtract(ammount));
    }
    @Transactional// "tout(commit) ou rien(rollback)"
    // doit charger compte complet -> modifie -> save compte-> affecter compte au transactoin -> save transaction
    public Transaction creatTransaction(Transaction transaction) {
        switch (transaction.getType()) {
            case "RETRAIT":
                System.out.println("voila la transaction qui je recoit:" + transaction);
                AccountBanking accountDes = accountRepo.findById(transaction.getAccountBankingDes().getId()) // accountdes{ id : number}
                        .orElseThrow(()->  new RuntimeException("account not faund ") );
                retrait(accountDes , transaction.getAmount());
                accountRepo.save(accountDes);
                transaction.setAccountBankingDes(accountDes);
                break;
            case "DEPOT" :
                AccountBanking accountDes1 = accountRepo.findById(transaction.getAccountBankingDes().getId())
                        .orElseThrow(()->  new RuntimeException("account not faund ") );
                depot(accountDes1 , transaction.getAmount());
                accountRepo.save(accountDes1);
                transaction.setAccountBankingDes(accountDes1);
                break;
            case "VIREMENT" :
                AccountBanking accountDes2 = accountRepo.findById(transaction.getAccountBankingDes().getId())
                        .orElseThrow(()->  new RuntimeException("account destination not faund ") );
                AccountBanking accountSrc = accountRepo.findById(transaction.getAccountBankingSrc().getId())
                        .orElseThrow(()->  new RuntimeException("account source not faund ") );
                virement(accountDes2 , accountSrc , transaction.getAmount());
                accountRepo.save(accountSrc);
                accountRepo.save(accountDes2);
                transaction.setAccountBankingDes(accountDes2);
                transaction.setAccountBankingSrc(accountSrc);
                break;
            default: throw new RuntimeException("la la mabghiiitch");
        }
        return transactionRepo.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }
    public Transaction getTransactionById(Long id){
        return transactionRepo.findById(id).orElseThrow(
                ()->  new RuntimeException("Transaction non trouvée : " + id)
        );
    }

    public List<Transaction> getTransactionsByAccountId(Long accountId) {
        return transactionRepo.findAllByAccountId(accountId);
    }

    @Transactional(readOnly = true)
    public List<DailyTransactionStats> getDailyStats(int days) {
        LocalDate startDate = LocalDate.now().minusDays(days - 1);
        List<Object[]> rows = transactionRepo.findDailyStatsRaw(startDate);

        return rows.stream()
                .map(row -> new DailyTransactionStats(
                        ((LocalDate) row[0]),
                        ((Number) row[1]).longValue(),
                        ((Number) row[2]).longValue(),
                        ((Number) row[3]).longValue()
                ))
                .toList();
    }

    public void deleteTransactionsOfAccount(Long id){
        transactionRepo.deleteAllInBatch(getTransactionsByAccountId(id));
    }


}
