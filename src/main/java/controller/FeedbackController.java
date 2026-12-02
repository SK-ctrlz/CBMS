package controller;

import model.Feedback;
import service.FeedbackService;

import java.util.List;

public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController() {
        this.service = new FeedbackService();
    }

    public boolean addFeedback(Feedback feedback) { return service.addFeedback(feedback); }
    public List<Feedback> getAllFeedback() { return service.getAllFeedback(); }
    public boolean updateFeedback(Feedback feedback) { return service.updateFeedback(feedback); }
    public boolean deleteFeedback(int feedbackId) { return service.deleteFeedback(feedbackId); }
}
