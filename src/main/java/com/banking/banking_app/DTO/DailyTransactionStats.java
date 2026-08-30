package com.banking.banking_app.DTO;

import java.time.LocalDate;

public record DailyTransactionStats (
        LocalDate date,
        long depot,
        long retrait,
        long virement
    ) {}
