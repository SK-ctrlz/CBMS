package model;

public class Feedback {

    private int feedbackId;
    private int complaintId;
    private int userId;
    private int rating;
    private String comments;
    private String feedbackDate;

    public Feedback() {
    }

    public Feedback(int feedbackId, int complaintId, int userId,
                    int rating, String comments, String feedbackDate) {
        this.feedbackId = feedbackId;
        this.complaintId = complaintId;
        this.userId = userId;
        this.rating = rating;
        this.comments = comments;
        this.feedbackDate = feedbackDate;
    }

    public int getFeedbackId() { return feedbackId; }
    public void setFeedbackId(int feedbackId) { this.feedbackId = feedbackId; }

    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public String getFeedbackDate() { return feedbackDate; }
    public void setFeedbackDate(String feedbackDate) { this.feedbackDate = feedbackDate; }
}
