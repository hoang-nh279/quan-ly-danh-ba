// Contact.java
public class Contact {
    private String phoneNumber;
    private String name;
    private String email;

    public Contact(String phoneNumber, String name, String email) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Số điện thoại: " + phoneNumber + ", Họ tên: " + name + ", Email: " + email;
    }

    public String toFileString(String delimiter) {
        return phoneNumber + delimiter + name + delimiter + email;
    }
}