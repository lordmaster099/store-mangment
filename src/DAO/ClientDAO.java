package DAO;

import java.util.List;

import Entity.Client;

public interface ClientDAO {
    void addClient(Client client);
    Client getClientByCIN(int CIN);
    List<Client> getAllClients();
    void updateClient(Client client);
    void deleteClient(int CIN);
}