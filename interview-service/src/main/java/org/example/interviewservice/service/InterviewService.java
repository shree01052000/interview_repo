package org.example.interviewservice.service;

import org.example.interviewservice.domain.Feedback;
import org.example.interviewservice.domain.Interview;
import org.example.interviewservice.domain.InterviewStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface InterviewService {

    Interview scheduleInterview(Interview interview);
    Feedback submitFeedback(Feedback feedback);
    Interview getInterviewById(Long id);
    Page<Interview> searchInterviews(String interviewerName, Long candidateId, InterviewStatus status, Pageable pageable);


}
