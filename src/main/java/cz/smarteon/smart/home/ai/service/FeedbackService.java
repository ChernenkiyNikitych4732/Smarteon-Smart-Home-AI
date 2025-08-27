package cz.smarteon.smart.home.ai.service;

import cz.smarteon.smart.home.ai.model.Feedback;

public interface FeedbackService {
    void processFeedback(Feedback feedback);
    void improveModelBasedOnFeedback(Feedback feedback);
}