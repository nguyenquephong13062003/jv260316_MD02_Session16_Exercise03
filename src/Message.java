import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
    private String sender;
    private String content;
    private LocalDateTime timestamp;

    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
        // Tự động gán thời gian hiện tại khi tin nhắn được tạo
        this.timestamp = LocalDateTime.now();
    }

    public String getSender() {
        return sender;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        // Format ngày giờ theo định dạng trong ảnh kết quả mẫu: [dd-MM-yyyy HH:mm]
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "[" + timestamp.format(formatter) + "] " + sender + ": " + content;
    }
}