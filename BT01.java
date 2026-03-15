package SS05;

import java.util.Scanner;
// [ Khá ] Kiểm tra định dạng email
public class BT01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập địa chỉ email cần kiểm tra: ");
        String input = scanner.nextLine();

        String email = input.trim();

        String regex = "^[A-Za-z0-9._]+@[A-Za-z0-9.]+\\.[A-Za-z]{2,6}$";

        if (email.matches(regex)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }
        scanner.close();
    }
}
