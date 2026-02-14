package mirea.tdsa1.DTO;

public class FeedBackResponse {
    String message;

    public FeedBackResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public FeedBackResponse() {
    }
}
