package org.example.interviewservice.repo;

import org.example.interviewservice.domain.Feedback;
import org.example.interviewservice.domain.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepo extends JpaRepository<Feedback,Long> {
    List<Feedback> findByInterviewId(Long interviewId);
}
