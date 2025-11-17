package org.example.userservice.api;

import org.apache.coyote.Response;
import org.example.userservice.domain.Candidate;
import org.example.userservice.domain.Interviewer;
import org.example.userservice.repo.CandidateRepo;
import org.example.userservice.repo.InterviewerRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private InterviewerRepo interviewerRepo;
    private CandidateRepo candidateRepo;

    public UserController(InterviewerRepo interviewerRepo, CandidateRepo candidateRepo) {
        this.interviewerRepo = interviewerRepo;
        this.candidateRepo = candidateRepo;
    }

    @GetMapping ("/candidates")
    public ResponseEntity<List<Candidate>> findAll() {
        return  new ResponseEntity<List<Candidate>>(candidateRepo.findAll(), HttpStatus.OK);
    }

    @GetMapping("/candidates/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable  Long id) {
        return candidateRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/interviewers")
    public ResponseEntity<List<Interviewer>> findAllInterviewers() {
        return  new ResponseEntity<>(interviewerRepo.findAll(), HttpStatus.OK);
    }

    @GetMapping("/interviewers/{id}")
    public ResponseEntity<Interviewer> getInterviewerById(@PathVariable  Long id) {
        return interviewerRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/interviewers/search")
    public ResponseEntity<List<Interviewer>> searchInterviewers(@RequestParam("q") String q) {
        List<Interviewer> list=interviewerRepo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(q,q);
        return ResponseEntity.ok(list);
    }



}
