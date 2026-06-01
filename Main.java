import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║       📱  KIỂM TRA SỐ ĐIỆN THOẠI  📱        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("Nhập các số điện thoại, phân cách bằng dấu phẩy (,)");
        System.out.println("Ví dụ: 0912345678, 0856789012, 12345, abc123");
        System.out.println("─".repeat(48));
        System.out.print("Nhập: ");
        String input = sc.nextLine().trim();

        // Tách chuỗi theo dấu phẩy
        String[] parts = input.split(",");

        List<String>   validList   = new ArrayList<>();
        List<String[]> invalidList = new ArrayList<>(); // [0]=phone, [1]=lý do lỗi

        // Kiểm tra từng số điện thoại
        for (String part : parts) {
            String phone = part.trim();

            if (phone.isEmpty()) continue; // bỏ qua ô trống

            try {
                InvalidPhoneNumberLengthException.validate(phone);
                validList.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                invalidList.add(new String[]{ phone, e.getMessage() });
            }
        }

        // ── Hiển thị kết quả ──────────────────────
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║                KẾT QUẢ KIỂM TRA             ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf( "║  Tổng số điện thoại nhập : %-17d║%n",
                validList.size() + invalidList.size());
        System.out.printf( "║  ✔ Hợp lệ                : %-17d║%n", validList.size());
        System.out.printf( "║  ✘ Không hợp lệ          : %-17d║%n", invalidList.size());
        System.out.println("╠══════════════════════════════════════════════╣");

        // Danh sách hợp lệ
        System.out.println("║  ✔ DANH SÁCH HỢP LỆ:                        ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        if (validList.isEmpty()) {
            System.out.println("║    (Không có số điện thoại hợp lệ)          ║");
        } else {
            for (int i = 0; i < validList.size(); i++) {
                System.out.printf("║    %2d. %-38s║%n", i + 1, validList.get(i));
            }
        }

        // Danh sách không hợp lệ
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║  ✘ DANH SÁCH KHÔNG HỢP LỆ:                  ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        if (invalidList.isEmpty()) {
            System.out.println("║    (Không có số điện thoại không hợp lệ)    ║");
        } else {
            for (int i = 0; i < invalidList.size(); i++) {
                String phone  = invalidList.get(i)[0];
                String reason = invalidList.get(i)[1];
                System.out.printf("║    %2d. %-15s → %-24s║%n",
                        i + 1, phone, reason);
            }
        }
        System.out.println("╚══════════════════════════════════════════════╝");

        sc.close();
    }
}