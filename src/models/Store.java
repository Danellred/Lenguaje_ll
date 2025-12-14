package models;

import java.time.LocalDateTime;

public class Store extends Entity {
    private Staff manager;
    private Address address;
    private LocalDateTime lastUpdate; // NUEVO

    public Store() {}

    public Store(int id, Staff manager, Address address, LocalDateTime lastUpdate) {
        super(id);
        this.manager = manager;
        this.address = address;
        this.lastUpdate = lastUpdate;
    }

    public Staff getManager() { return manager; }
    public void setManager(Staff manager) { this.manager = manager; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public LocalDateTime getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(LocalDateTime lastUpdate) { this.lastUpdate = lastUpdate; }

    @Override
    public String toString() {
        return "Store { " +
                "id=" + id +
                ", manager=" + (manager != null ? manager.getId() : "null") +
                ", address=" + (address != null ? address.getId() : "null") +
                ", lastUpdate=" + lastUpdate +
                " }";
    }
}
