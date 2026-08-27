package com.banking.banking_app.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    private String reference;
    private LocalDateTime dateOperation;
    private Boolean isValid;
    private String type;
    @ManyToOne
    @JoinColumn(name = "Account_Src")
    private AccountBanking accountBankingSrc;
    @ManyToOne
    @JoinColumn(name = "Account_Des")
    private AccountBanking accountBankingDes;
}
