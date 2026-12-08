package ma.formations.msa.accountservice.entities;

public class Customer {
    private Long id;
    private String firstName;
    private String lastName;

    public Customer() {}
    public Customer(Long id, String firstName, String lastName) { this.id=id; this.firstName=firstName; this.lastName=lastName; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    @Override public String toString() { return "Customer{id=" + id + ", firstName='" + firstName + "', lastName='" + lastName + "'}"; }
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String firstName; private String lastName;
        public Builder id(Long id) { this.id=id; return this; }
        public Builder firstName(String firstName) { this.firstName=firstName; return this; }
        public Builder lastName(String lastName) { this.lastName=lastName; return this; }
        public Customer build() { return new Customer(id, firstName, lastName); }
    }
}
