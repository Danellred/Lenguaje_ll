package models;

import java.time.LocalDateTime;

public class Staff extends Entity {
    private String firstName;
    private String lastName;
    private Address address;
    private String email;
    private Store store;
    private boolean active;
    private String username;
    private String password;

    // NUEVO ATRIBUTO
    private LocalDateTime lastUpdate;

    public Staff() {}

    public Staff(int id, String firstName, String lastName, Address address,
                 String email, Store store, boolean active,
                 String username, String password, LocalDateTime lastUpdate) {
        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.email = email;
        this.store = store;
        this.active = active;
        this.username = username;
        this.password = password;
        this.lastUpdate = lastUpdate;
    }

    // Getters y setters normales
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // GETTER y SETTER para lastUpdate
    public LocalDateTime getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(LocalDateTime lastUpdate) { this.lastUpdate = lastUpdate; }

    @Override
    public String toString() {
        return "Staff { " +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", address=" + (address != null ? address.getId() : "null") +
                ", email='" + email + '\'' +
                ", store=" + (store != null ? store.getId() : "null") +
                ", active=" + active +
                ", username='" + username + '\'' +
                ", lastUpdate=" + lastUpdate +
                " }";
    }
}
