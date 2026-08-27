package com.banking.banking_app.controller;

import com.banking.banking_app.models.Client;
import com.banking.banking_app.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//@CrossOrigin(origins = "http://localhost:3000/")
@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {
    // injection by filed
    @Autowired
    ClientService clientService;

    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        return new ResponseEntity<>(clientService.getAllClients(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getClient(@PathVariable Long id) {
        Client client = clientService.getClient(id);
        if (client != null)
            return new ResponseEntity<>(client, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> addClient(@RequestBody Client client) {
        Client client1 ;
        try{
            client1 =clientService.addClient(client);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage() , HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(client1, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateClient(@RequestBody Client client , @PathVariable Long id){
        Client client1;
        try {
            client1 = clientService.updateClient(client, id);
        }catch (Exception e) {
            return new ResponseEntity<>("failed update",HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (client1 != null)
            return new ResponseEntity<>(client1 , HttpStatus.OK);
        else
            return new ResponseEntity<>( "failed update", HttpStatus.BAD_REQUEST);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
        return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/search")
    public ResponseEntity<?> searchClient(@RequestParam  String keyword){
        List<Client> clients;
        System.out.println(keyword);

        try {
            clients = clientService.searchClient(keyword);
        }catch (Exception e){

            return new ResponseEntity<>(e.getMessage() , HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(clients,  HttpStatus.OK);
    }
}
