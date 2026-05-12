package Model;

public class User {
    private int userId;
    private String username;
    private String password; // Dùng khi làm tính năng Đăng nhập
    private String fullName;
    private String avatarUrl;

    // Constructor mặc định
    public User() {
    }

    // Constructor đầy đủ để khởi tạo nhanh khi lấy dữ liệu từ DAO
    public User(int userId, String fullName, String username) {
        this.userId = userId;
        this.fullName = fullName;
        this.username = username;
    }

    // Getter và Setter (Bắt buộc phải có để các thư viện như JSTL có thể đọc dữ liệu)
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
}