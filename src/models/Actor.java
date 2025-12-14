package models;

public class Actor extends Entity {
    private String firstName;
    private String lastName;
    private String lastUpdate;

    public Actor(){}

    public Actor (int id,String fistName, String lastName, String lastUpdate){
        super(id);

        this.firstName = fistName;
        this.lastName = lastName;
        this.lastUpdate = lastUpdate;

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

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    @Override
    public String toString() {
        return "Actor { " +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", lastUpdate='" + lastUpdate + '\'' +
                ", active=" + active +
                " }";
    }

    
}
