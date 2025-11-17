package org.example.interviewservice.client;


import org.example.interviewservice.client.dto.CandidateDto;
import org.example.interviewservice.client.dto.InterviewerDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="user-service")
public interface UserServiceClient {
    @GetMapping("/api/users/candidates")
    CandidateDto findAll() ;

    @GetMapping("/api/users/candidates/{id}")
    CandidateDto getCandidateById(@PathVariable Long id);

    @GetMapping("/api/users/interviewers")
    InterviewerDto findAllInterviewers();

    @GetMapping("/api/users/interviewers/{id}")
    InterviewerDto getInterviewerById(@PathVariable  Long id);

    @GetMapping("/api/users/interviewers/search")
    List<InterviewerDto> searchInterviewers(@RequestParam("q") String q);
}
