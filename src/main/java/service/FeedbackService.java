package service;

import model.Feedback;
import repository.FeedbackRepository;

import java.util.List;

public class FeedbackService {

    private final FeedbackRepository repository;

    public FeedbackService() {
        this.repository = new FeedbackRepository();
    }

    public boolean addFeedback(Feedback feedback) {
        return repository.addFeedback(feedback);
    }

    public List<Feedback> getAllFeedback() {
        return repository.getAllFeedback();
    }

    public boolean updateFeedback(Feedback feedback) {
        return repository.updateFeedback(feedback);
    }

    public boolean deleteFeedback(int feedbackId) {
        return repository.deleteFeedback(feedbackId);
    }
}
