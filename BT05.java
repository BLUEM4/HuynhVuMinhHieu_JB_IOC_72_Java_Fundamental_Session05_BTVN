package SS05;

import java.util.Scanner;

public class BT05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";
        int choice;

        do {
            System.out.println("\n********************* MENU *********************");
            System.out.println("1. Nhập chuỗi");
            System.out.println("2. Đếm số ký tự thường, hoa, số, đặc biệt");
            System.out.println("3. Đảo ngược chuỗi");
            System.out.println("4. Kiểm tra Palindrome");
            System.out.println("5. Chuẩn hóa chuỗi (xóa khoảng trắng, viết hoa đầu)");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập chuỗi: ");
                    input = scanner.nextLine();
                    break;
                case 2:
                    countCharacters(input);
                    break;
                case 3:
                    reverseString(input);
                    break;
                case 4:
                    checkPalindrome(input);
                    break;
                case 5:
                    input = formatString(input);
                    System.out.println("Chuỗi sau khi chuẩn hóa: " + input);
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 6);
    }

    // Chức năng 2: Đếm ký tự
    public static void countCharacters(String str) {
        int lower = 0, upper = 0, digit = 0, special = 0;
        for (char c : str.toCharArray()) {
            if (Character.isLowerCase(c)) lower++;
            else if (Character.isUpperCase(c)) upper++;
            else if (Character.isDigit(c)) digit++;
            else if (!Character.isWhitespace(c)) special++;
        }
        System.out.println("Chữ thường: " + lower + " | Chữ hoa: " + upper);
        System.out.println("Chữ số: " + digit + " | Đặc biệt: " + special);
    }

    // Chức năng 3: Đảo ngược
    public static void reverseString(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Chuỗi đảo ngược: " + reversed);
    }

    // Chức năng 4: Palindrome
    public static void checkPalindrome(String str) {
        String cleanStr = str.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(cleanStr).reverse().toString();
        if (cleanStr.equals(reversed) && !cleanStr.isEmpty()) {
            System.out.println("Đây là chuỗi Palindrome.");
        } else {
            System.out.println("Không phải là chuỗi Palindrome.");
        }
    }

    // Chức năng 5: Chuẩn hóa
    public static String formatString(String str) {
        if (str == null || str.trim().isEmpty()) return "";
        // Xóa khoảng trắng dư thừa
        str = str.trim().replaceAll("\\s+", " ");
        // Viết hoa chữ cái đầu
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
