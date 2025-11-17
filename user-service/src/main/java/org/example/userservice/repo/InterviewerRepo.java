package org.example.userservice.repo;

import org.example.userservice.domain.Interviewer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InterviewerRepo extends JpaRepository<Interviewer, Long> {
    List<Interviewer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
}
