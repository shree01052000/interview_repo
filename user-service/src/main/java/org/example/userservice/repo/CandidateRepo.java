package org.example.userservice.repo;

import org.example.userservice.domain.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CandidateRepo extends JpaRepository<Candidate, Long> {

}
