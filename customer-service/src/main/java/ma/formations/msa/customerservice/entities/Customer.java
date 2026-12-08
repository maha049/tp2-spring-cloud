package ma.formations.msa.customerservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    public Customer() {}
    public Customer(Long id, String firstName, String lastName, String email) { this.id=id; this.firstName=firstName; this.lastName=lastName; this.email=email; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String firstName; private String lastName; private String email;
        public Builder id(Long id) { this.id=id; return this; }
        public Builder firstName(String firstName) { this.firstName=firstName; return this; }
        public Builder lastName(String lastName) { this.lastName=lastName; return this; }
        public Builder email(String email) { this.email=email; return this; }
        public Customer build() { return new Customer(id, firstName, lastName, email); }
    }
}
