package com.banking.banking_app.services;

import com.banking.banking_app.models.AccountBanking;
import com.banking.banking_app.models.Client;
import com.banking.banking_app.repository.ClientRepo;
import com.banking.banking_app.repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClientService {

    @Autowired
    ClientRepo clientRepo;


    public List<Client> getAllClients() {
        return clientRepo.findAll();
    }

    public Client getClient(Long id) {
        return clientRepo.findById(id)
                .orElse(null);
    }

    public Client addClient(Client client) {
        return clientRepo.save(client);
    }

    public Client updateClient(Client client , Long id) {
        Client client1 = getClient(id);
        client1.setCIN(client.getCIN());
        client1.setName(client.getName());
        client1.setEmail(client.getEmail());
        client1.setPhoneNumber(client.getPhoneNumber());
        client1.setIsActive(client.getIsActive());
        return  clientRepo.save(client1);
    }

    public void deleteClient(Long id) {

        clientRepo.deleteById(id);
    }

    public List<Client> searchClient(String keyword) {
        return clientRepo.searchClients(keyword);
    }
}
