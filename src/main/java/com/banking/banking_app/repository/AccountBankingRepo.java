package com.banking.banking_app.repository;

import com.banking.banking_app.models.AccountBanking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AccountBankingRepo extends JpaRepository<AccountBanking , Long> {


    @Query("SELECT a FROM AccountBanking a WHERE " +
            "LOWER(a.RIB) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(a.type) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(a.currency) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<AccountBanking> searchAccountBanking(@Param("keyword") String keyword);

    List<AccountBanking> findByClientId(Long clientId);

}
