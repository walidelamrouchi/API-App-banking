package com.banking.banking_app.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CardBanking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String PAN ; // Primary Account Number
    //localedatetime prend date + heure aussi
    private LocalDate dateExp;
    private Double ceilingDay; // la quantity maximal par jour
    private Boolean  isActive;

    @JoinColumn(name = "Account_id")
    @ManyToOne
    private AccountBanking accountBanking;

}

