package com.banking.banking_app.repository;

import com.banking.banking_app.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.time.LocalDate;

public interface TransactionRepo extends JpaRepository<Transaction , Long> {
    @Query("SELECT t FROM Transaction t WHERE " +
            "t.accountBankingDes.id = :accountId OR " +
            "t.accountBankingSrc.id = :accountId " +
            "ORDER BY t.dateOperation DESC")
    List<Transaction> findAllByAccountId(@Param("accountId") Long accountId);

    @Query(value = """
        SELECT 
            DATE(date_operation) as jour,
            COUNT(*) FILTER (WHERE type = 'DEPOT') as depot,
            COUNT(*) FILTER (WHERE type = 'RETRAIT') as retrait,
            COUNT(*) FILTER (WHERE type = 'VIREMENT') as virement
        FROM transaction 
        WHERE date_operation >= :startDate
        GROUP BY DATE(date_operation)
        ORDER BY jour ASC
    """ ,nativeQuery = true )
    List<Object[]> findDailyStatsRaw(@Param("startDate")  LocalDate  startDate);
}
