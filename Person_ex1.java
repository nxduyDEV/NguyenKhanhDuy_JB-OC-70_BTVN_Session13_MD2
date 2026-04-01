public class Person_ex1 {
    private String name;
    private String email;
    private String phone;
    public Person_ex1(String name, String email, String phone) {
        this.name = name; this.email = email; this.phone = phone;
    }
    public String getEmail() { return email; }
    @Override
    public String toString() {
        return "Ten: " + name + " | Email: " + email + " | SDT: " + phone;
    }
}