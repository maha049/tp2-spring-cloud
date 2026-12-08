package ma.formations.msa.accountservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

import java.time.LocalDate;

@Entity
public class BankAccount {
    @Id
    private String id;
    private Double balance;
    private LocalDate createdAt;
    @Enumerated(EnumType.STRING)
    private AccountType type;
    private String currency;
    private Long customerId;
    @Transient
    private Customer customer;

    public BankAccount() {}
    public BankAccount(String id, Double balance, LocalDate createdAt, AccountType type, String currency, Long customerId, Customer customer) {
        this.id = id; this.balance = balance; this.createdAt = createdAt; this.type = type; this.currency = currency; this.customerId = customerId; this.customer = customer;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
    public AccountType getType() { return type; }
    public void setType(AccountType type) { this.type = type; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String id; private Double balance; private LocalDate createdAt; private AccountType type; private String currency; private Long customerId; private Customer customer;
        public Builder id(String id) { this.id=id; return this; }
        public Builder balance(Double balance) { this.balance=balance; return this; }
        public Builder createdAt(LocalDate createdAt) { this.createdAt=createdAt; return this; }
        public Builder type(AccountType type) { this.type=type; return this; }
        public Builder currency(String currency) { this.currency=currency; return this; }
        public Builder customerId(Long customerId) { this.customerId=customerId; return this; }
        public Builder customer(Customer customer) { this.customer=customer; return this; }
        public BankAccount build() { return new BankAccount(id, balance, createdAt, type, currency, customerId, customer); }
    }
}
