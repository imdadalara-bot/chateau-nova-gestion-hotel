public class Client {
    private String name;
    private String email;
    private String phone;
    public Client(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Client)) return false;
        Client client = (Client) other;
        return email.equals(client.email);
    }
    @Override
    public int hashCode() {
        return email.hashCode();
    }
}
