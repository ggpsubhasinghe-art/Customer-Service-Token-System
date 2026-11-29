/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokensystem;

/**
 *
 * @author geeth
 */






import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Token {
    public enum Status {
        WAITING,
        SERVING,
        COMPLETED,
        SKIPPED
    }

    private final int number;
    private final String code;
    private final String customerName;
    private final String serviceType;
    private final String arrivalTime;
    private Status status;

    public Token(int number, String customerName, String serviceType) {
        this.number = number;
        this.code = String.format("T-%03d", number);
        this.customerName = (customerName == null || customerName.trim().isEmpty())
                ? "Walk-in Customer"
                : customerName.trim();
        this.serviceType = serviceType;
        this.arrivalTime = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"));
        this.status = Status.WAITING;
    }

    public int getNumber() {
        return number;
    }

    public String getCode() {
        return code;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}