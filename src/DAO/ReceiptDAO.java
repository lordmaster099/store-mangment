package DAO;

import java.util.List;

import Entity.Receipt;

public interface ReceiptDAO {
    void addReceipt(Receipt receipt);
    Receipt getReceiptById(int id);
    List<Receipt> getAllReceipts();
    void deleteReceipt(int id);
}
