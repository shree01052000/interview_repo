package org.example.interviewservice.repo;

import org.example.interviewservice.domain.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewRepo extends JpaRepository<Interview,Long> {
}
