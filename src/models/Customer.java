package models;
import java.time.LocalDateTime;

public class Customer extends Entity{
    private int storeId;
    private String firstName;
    private String lastName;
    private String email;
    private int addressId;
    private LocalDateTime createDate;
    private LocalDateTime lastUpdate;

    public Customer() {
        super();
    }

    public Customer(int id, int storeId, String firstName, String lastName, 
                    String email, int addressId, LocalDateTime createDate, LocalDateTime lastUpdate) {

        super(id);
        this.storeId = storeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.addressId = addressId;
        this.createDate = createDate;
        this.lastUpdate = lastUpdate;
    }

    // Getters y Setters

    public int getStoreId() {
        return storeId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
    

