package Entity;

import java.time.LocalDateTime;

public class Receipt {
    private int id;
    private int clientCIN;  // References Client.CIN
    private int productId;  // References Product.id
    private LocalDateTime date;
    private int amount;

    public Receipt() {
    }
    public Receipt(int id, int clientCIN, int productId, LocalDateTime date, int amount) {
        this.id = id;
        this.clientCIN = clientCIN;
        this.productId = productId;
        this.date = date;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getClientCIN() {
        return clientCIN;
    }
    public void setClientCIN(int clientCIN) {
        this.clientCIN = clientCIN;
    }

    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public LocalDateTime getDate() {
        return date;
    }
    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Receipt{" +
                "(" + id +
                ") clientCIN=" + clientCIN +
                ", productId=" + productId +
                ", date=" + date +
                ", amount=" + amount +
                '}';
    }

    
}
