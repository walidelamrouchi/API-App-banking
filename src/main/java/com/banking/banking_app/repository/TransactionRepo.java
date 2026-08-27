package com.banking.banking_app.repository;

import com.banking.banking_app.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction , Long> {
    @Query("SELECT t FROM Transaction t WHERE " +
            "t.accountBankingDes.id = :accountId OR " +
            "t.accountBankingSrc.id = :accountId " +
            "ORDER BY t.dateOperation DESC")
    List<Transaction> findAllByAccountId(@Param("accountId") Long accountId);
}
