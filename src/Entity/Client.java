package Entity;

import java.time.LocalDate;

public class Client {
    private int cin;
    private String firstName;
    private String lastName;
    private int phoneNumber;
    private LocalDate joinDate;

    public Client() {
    }
    public Client(int cin, String firstName, String lastName, int phoneNumber, LocalDate joinDate) {
        this.cin = cin;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.joinDate = joinDate;
    }


    public int getCin() {
        return cin;
    }
    public void setCin(int cin) {
        this.cin = cin;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }
    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    @Override
    public String toString() {
        return "Client{" +
                "(" + cin +
                ") Full name='" + firstName + lastName + '\'' +
                ", Phone number=" + phoneNumber +
                ", the day this client joined us =" + joinDate +
                '}';
    }


}
