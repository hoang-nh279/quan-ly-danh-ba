// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager contactManager = new ContactManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        contactManager.displayAll();
                        break;
                    case 2:
                        addNewContact(contactManager, scanner);
                        break;
                    case 3:
                        updateExistingContact(contactManager, scanner);
                        break;
                    case 4:
                        deleteContact(contactManager, scanner);
                        break;
                    case 5:
                        searchContact(contactManager, scanner);
                        break;
                    case 0:
                        System.out.println("Thoát chương trình. Tạm biệt!");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập một số.");
                choice = -1;
            }
        } while (choice != 0);

        scanner.close();
    }


    private static void showMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Xem danh sách");
        System.out.println("2. Thêm mới");
        System.out.println("3. Cập nhật");
        System.out.println("4. Xóa");
        System.out.println("5. Tìm kiếm theo tên");
        System.out.println("0. Thoát");
        System.out.println("================");
        System.out.print("Chọn chức năng: ");
    }

    private static void addNewContact(ContactManager manager, Scanner scanner) {
        String phone, name, email;

        do {
            System.out.print("Nhập số điện thoại: ");
            phone = scanner.nextLine();
            if (!manager.isValidPhoneNumber(phone)) continue;
            if (manager.isPhoneNumberExist(phone)) {
                System.err.println("Lỗi: Số điện thoại này đã tồn tại trong danh bạ.");
            } else {
                break;
            }
        } while (true);

        do {
            System.out.print("Nhập họ tên: ");
            name = scanner.nextLine();
        } while (!manager.isValidName(name));

        do {
            System.out.print("Nhập email: ");
            email = scanner.nextLine();
        } while (!manager.isValidEmail(email));

        manager.addContact(new Contact(phone, name, email));
    }

    private static void updateExistingContact(ContactManager manager, Scanner scanner) {
        String phone, newName, newEmail;

        System.out.print("Nhập số điện thoại cần cập nhật: ");
        phone = scanner.nextLine();
        if (!manager.isPhoneNumberExist(phone)) {
            System.err.println("Không tìm thấy số điện thoại trong danh bạ.");
            return;
        }

        do {
            System.out.print("Nhập họ tên mới: ");
            newName = scanner.nextLine();
        } while (!manager.isValidName(newName));

        do {
            System.out.print("Nhập email mới: ");
            newEmail = scanner.nextLine();
        } while (!manager.isValidEmail(newEmail));

        manager.updateContact(phone, newName, newEmail);
    }

    private static void deleteContact(ContactManager manager, Scanner scanner) {
        String phone;
        System.out.print("Nhập số điện thoại cần xóa: ");
        phone = scanner.nextLine();
        if (!manager.isPhoneNumberExist(phone)) {
            System.err.println("Không tìm thấy số điện thoại trong danh bạ.");
            return;
        }

        System.out.print("Bạn có chắc muốn xóa? (Y/N): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            manager.deleteContact(phone);
        } else {
            System.out.println("Hủy bỏ thao tác xóa.");
        }
    }


    private static void searchContact(ContactManager manager, Scanner scanner) {
        System.out.print("Nhập tên (hoặc một phần tên) để tìm kiếm: ");
        String keyword = scanner.nextLine();
        manager.searchByName(keyword);
    }
}