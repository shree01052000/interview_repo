package org.example.interviewservice.api;

import org.example.interviewservice.domain.Feedback;
import org.example.interviewservice.domain.Interview;
import org.example.interviewservice.domain.InterviewStatus;
import org.example.interviewservice.repo.FeedbackRepo;
import org.example.interviewservice.repo.InterviewRepo;
import org.example.interviewservice.service.InterviewService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    private final InterviewService interviewService;
    private final InterviewRepo interviewRepo;
    private final FeedbackRepo feedbackRepo;

    public InterviewController(InterviewService interviewService, InterviewRepo interviewRepo, FeedbackRepo feedbackRepo) {
        this.interviewService = interviewService;
        this.interviewRepo = interviewRepo;
        this.feedbackRepo = feedbackRepo;
    }


    @PostMapping
    public ResponseEntity<Interview> scheduleInterview(@RequestBody Interview interview) {
        Interview scheduleInterview = interviewService.scheduleInterview(interview);
        return ResponseEntity.status(201).body(scheduleInterview);
    }

    @PostMapping("/{id}/feedback")
    public ResponseEntity<?> submitFeedback(@PathVariable Long id, @RequestBody Feedback feedback) {

        if (!id.equals(feedback.getInterviewId())) {
            return ResponseEntity.badRequest().body("Interview Id doesn't match");
        }

        Feedback submittedFeedback = interviewService.submitFeedback(feedback);
        return ResponseEntity.status(201).body(submittedFeedback);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Interview> getInterviewById(@PathVariable Long id) {
        return ResponseEntity.status(200).body(interviewService.getInterviewById(id));
    }

    @GetMapping
    public ResponseEntity<Page<Interview>> searchInterview(@RequestParam(required = false) String interviewerName,
                                                           @RequestParam(required = false) Long candidateId,
                                                           @RequestParam(required = false)InterviewStatus status, Pageable pageable) {

        Page<Interview> page=interviewService.searchInterviews(interviewerName, candidateId, status, pageable);
        return ResponseEntity.ok(page);


    }

}
