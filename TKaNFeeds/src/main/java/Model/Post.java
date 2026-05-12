package Model;

import java.sql.Timestamp;

public class Post {
    private int postId;
    private String fullName; // Để hiển thị tên người đăng
    private String content;
    private Timestamp createdAt;

    // Constructors, Getters và Setters
    public Post(int postId, String fullName, String content, Timestamp createdAt) {
        this.postId = postId;
        this.fullName = fullName;
        this.content = content;
        this.createdAt = createdAt;
    }
    public Post() {
    	
    }
	public int getPostId() {
		return postId;
	}
	public void setPostId(int postId) {
		this.postId = postId;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
    
}