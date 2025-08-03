// ContactManager.java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private static final String FILE_NAME = "contacts.csv"; // Tên tệp dữ liệu
    private static final String DELIMITER = ";";             // Dấu phân cách
    private List<Contact> contacts;
    public boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            System.err.println("Lỗi: Số điện thoại không được để trống.");
            return false;
        }
        if (!phone.matches("^[0-9]{9,11}$")) {
            System.err.println("Lỗi: Số điện thoại phải là chuỗi số có độ dài từ 9 đến 11.");
            return false;
        }
        return true;
    }
    public boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.err.println("Lỗi: Email không được để trống.");
            return false;
        }
        if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
            System.err.println("Lỗi: Định dạng email không hợp lệ.");
            return false;
        }
        return true;
    }
    public boolean isPhoneNumberExist(String phone) {
        return findContactByPhoneNumber(phone) != null;
    }
    public boolean isValidName(String name) {
        if (name == null || name.trim().length() < 2) {
            System.err.println("Lỗi: Họ tên không được để trống và phải có ít nhất 2 ký tự.");
            return false;
        }
        return true;
    }

    public ContactManager() {
        this.contacts = new ArrayList<>();
        loadContactsFromFile();
    }


    private void loadContactsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Tệp dữ liệu không tồn tại. Bắt đầu với danh bạ trống.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(DELIMITER);
                if (parts.length == 3) {
                    String phone = parts[0].trim();
                    String name = parts[1].trim();
                    String email = parts[2].trim();
                    contacts.add(new Contact(phone, name, email));
                }
            }
            System.out.println("Đã tải " + contacts.size() + " liên hệ từ tệp " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc tệp: " + e.getMessage());
        }
    }


    private void saveContactsToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Contact contact : contacts) {
                bw.write(contact.toFileString(DELIMITER));
                bw.newLine();
            }
            System.out.println("Đã lưu " + contacts.size() + " liên hệ vào tệp " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi tệp: " + e.getMessage());
        }
    }


    public void displayAll() {
        if (contacts.isEmpty()) {
            System.out.println("Danh bạ trống.");
        } else {
            System.out.println("===== DANH SÁCH DANH BẠ =====");
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
            System.out.println("=============================");
        }
    }

    public void addContact(Contact c) {
        contacts.add(c);
        saveContactsToFile();
        System.out.println("Đã thêm liên hệ mới thành công.");
    }

    public void updateContact(String phone, String newName, String newEmail) {
        Contact foundContact = findContactByPhoneNumber(phone);
        if (foundContact != null) {
            foundContact.setName(newName);
            foundContact.setEmail(newEmail);
            saveContactsToFile();
            System.out.println("Cập nhật liên hệ thành công.");
        } else {
            System.out.println("Không tìm thấy số điện thoại: " + phone);
        }
    }

    public void deleteContact(String phone) {
        Contact foundContact = findContactByPhoneNumber(phone);
        if (foundContact != null) {
            contacts.remove(foundContact);
            saveContactsToFile();
            System.out.println("Xóa liên hệ thành công.");
        } else {
            System.out.println("Không tìm thấy số điện thoại: " + phone);
        }
    }

    public void searchByName(String keyword) {
        boolean found = false;
        System.out.println("===== KẾT QUẢ TÌM KIẾM =====");
        for (Contact contact : contacts) {
            if (contact.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(contact);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy liên hệ nào có tên chứa '" + keyword + "'.");
        }
        System.out.println("===========================");
    }

    private Contact findContactByPhoneNumber(String phone) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phone)) {
                return contact;
            }
        }
        return null;
    }
}