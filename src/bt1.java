import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class bt1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập email từ bàn phím
        System.out.print("Nhập địa chỉ email: ");
        String email = scanner.nextLine();

        email = email.trim();

        // Biểu thức chính quy kiểm tra email hợp lệ
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";

        // Kiểm tra bằng regex
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);

        // Kết quả
        if (matcher.matches()) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }

        scanner.close();

    }
}
