package Q4;

public class Organization {
    protected int id;
    protected String name;
    protected String address;
    protected String email;

    public Organization(int id, String name, String address, String email) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("Organization[ID=%d, Name=%s, Address=%s, Email=%s]",
                id, name, address, email);
    }
}
