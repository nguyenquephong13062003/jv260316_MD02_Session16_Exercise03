import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatApp {
    // Sử dụng List để lưu trữ toàn bộ lịch sử tin nhắn
    private static final List<Message> messages = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine().trim();

            // Thêm tin nhắn mới vào danh sách
            messages.add(new Message(sender, content));

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String action = scanner.nextLine().trim();

            switch (action.toLowerCase()) {
                case "history":
                    System.out.println("Lịch sử chat:");
                    // Java 8: Sử dụng forEach kết hợp Method Reference để in danh sách
                    messages.forEach(System.out::println);
                    break;

                case "filter":
                    System.out.println("Nhập tên người gửi để lọc:");
                    String filterSender = scanner.nextLine().trim();
                    System.out.println("Tin nhắn từ " + filterSender + ":");

                    // Java 8: Sử dụng Stream API và Lambda để lọc tin nhắn theo người gửi
                    messages.stream()
                            .filter(m -> m.getSender().equalsIgnoreCase(filterSender))
                            .forEach(System.out::println);
                    break;

                case "date":
                    System.out.println("Nhập ngày (dd-MM-yyyy):");
                    String dateStr = scanner.nextLine().trim();
                    try {
                        // Cố gắng parse chuỗi ngày nhập vào
                        LocalDate filterDate = LocalDate.parse(dateStr, DATE_FORMATTER);
                        System.out.println("Tin nhắn trong ngày " + dateStr + ":");

                        // Java 8: Dùng Stream API lọc các tin nhắn có phần LocalDate trùng khớp
                        messages.stream()
                                .filter(m -> m.getTimestamp().toLocalDate().equals(filterDate))
                                .forEach(System.out::println);

                    } catch (DateTimeParseException e) {
                        // Xử lý ngoại lệ nếu người dùng nhập sai định dạng
                        System.out.println("Lỗi: Định dạng ngày không hợp lệ. Vui lòng nhập đúng định dạng dd-MM-yyyy.");
                    }
                    break;

                default:
                    // Bỏ qua nếu người dùng không nhập lệnh cụ thể và tiếp tục vòng lặp
                    break;
            }
        }
        System.out.println("Đã thoát ứng dụng chat.");
    }
}