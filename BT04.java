package SS05;
// [ Giỏi ] Tạo mã giả ngẫu nhiên
import java.util.Random;
import java.util.Scanner;

public class BT04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Nhập độ dài n : ");
        int n = scanner.nextInt();

        // Kiểm tra điều kiện n
        if (n < 1 || n > 1000) {
            System.out.println("Độ dài không hợp lệ!");
            return;
        }

        String alphaNumeric = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            // Lấy một chỉ số ngẫu nhiên từ 0 đến alphaNumeric.length() - 1
            int randomIndex = random.nextInt(alphaNumeric.length());

            // Lấy ký tự tại vị trí đó và thêm vào StringBuilder
            char randomChar = alphaNumeric.charAt(randomIndex);
            sb.append(randomChar);
        }

        String result = sb.toString();
        System.out.println("Mã ngẫu nhiên tạo ra: " + result);
        System.out.println("Độ dài thực tế: " + result.length());

        scanner.close();
    }
}
