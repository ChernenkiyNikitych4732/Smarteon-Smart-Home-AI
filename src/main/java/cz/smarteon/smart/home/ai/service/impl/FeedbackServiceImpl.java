package cz.smarteon.smart.home.ai.service.impl;

import cz.smarteon.smart.home.ai.model.Feedback;
import cz.smarteon.smart.home.ai.service.FeedbackService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private static final Logger log = LoggerFactory.getLogger(FeedbackServiceImpl.class);

    @Override
    public void processFeedback(Feedback feedback) {
        if (feedback.getSubmittedAt() == null) {
            feedback.setSubmittedAt(LocalDateTime.now());
        }
        
        log.info("Feedback received for response {}: rating {}", 
                feedback.getResponseId(), feedback.getRating());
        improveModelBasedOnFeedback(feedback);
    }

    @Override
    public void improveModelBasedOnFeedback(Feedback feedback) {
        log.info("Model improvement triggered based on feedback: {}", feedback.getComments());
    }
}