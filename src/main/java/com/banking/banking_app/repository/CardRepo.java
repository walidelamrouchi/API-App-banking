package com.banking.banking_app.repository;

import com.banking.banking_app.models.CardBanking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepo extends JpaRepository<CardBanking, Long> {

    List<CardBanking> findByAccountBankingId(Long accountId);

    @Query("SELECT c FROM CardBanking c WHERE " +
            "LOWER(c.PAN) LIKE LOWER(CONCAT('%', :keyword, '%'))")

    List<CardBanking> searchCards(@Param("keyword") String keyword);
}