package com.banking.banking_app.repository;

import com.banking.banking_app.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClientRepo extends JpaRepository<Client , Long> {
    //JPQL — Java Persistence Query Language. (class , champs)
    @Query("Select c  From Client c Where " +
            "LOWER(c.name) Like LOWER(:keyword) " +
            "OR LOWER(c.email) LIKE LOWER(:keyword)" +
            "OR LOWER(c.CIN) LIKE LOWER(:keyword)" +
            "OR LOWER(c.phoneNumber) LIKE LOWER(:keyword)")
    List<Client> searchClients(String keyword);
}
