package org.example.interviewservice.service.Impl;


import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.example.interviewservice.client.UserServiceClient;
import org.example.interviewservice.client.dto.CandidateDto;
import org.example.interviewservice.client.dto.InterviewerDto;
import org.example.interviewservice.domain.Feedback;
import org.example.interviewservice.domain.Interview;
import org.example.interviewservice.domain.InterviewStatus;
import org.example.interviewservice.repo.FeedbackRepo;
import org.example.interviewservice.repo.InterviewRepo;
import org.example.interviewservice.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@Transactional
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepo interviewRepo;
    private final FeedbackRepo feedbackRepo;
    private final UserServiceClient userServiceClient;

    public InterviewServiceImpl(InterviewRepo interviewRepo, FeedbackRepo feedbackRepo, UserServiceClient userServiceClient) {
        this.interviewRepo = interviewRepo;
        this.feedbackRepo = feedbackRepo;
        this.userServiceClient = userServiceClient;
    }


    @Override
    public Interview scheduleInterview(Interview interview) {
        CandidateDto candidate=userServiceClient.getCandidateById(interview.getCandidateId());
        if(candidate==null){
            throw new EntityNotFoundException("candidate not found"+interview.getCandidateId());
        }
        for(Long interviewerId: interview.getInterviewerId()){
            InterviewerDto interviewerDto=userServiceClient.getInterviewerById(interviewerId);
            if(interviewerDto==null){
                throw new EntityNotFoundException("interviewer not found"+interviewerId);
            }
        }
        interview.setStatus(InterviewStatus.SCHEDULED);
        return interviewRepo.save(interview);
    }

    @Override
    public Feedback submitFeedback(Feedback feedback) {
        Interview interview = interviewRepo.findById(feedback.getInterviewId())
                .orElseThrow(() -> new EntityNotFoundException("Interview not found " + feedback.getInterviewId()));

        // check interviewer is assigned
        if (!interview.getInterviewerId().contains(feedback.getInterviewerId())) {
            throw new IllegalArgumentException("Interviewer not assigned to this interview");
        }

        return feedbackRepo.save(feedback);
    }


    @Override
    public Interview getInterviewById(Long id) {

        return interviewRepo.findById(id).orElseThrow(()->new EntityNotFoundException("interview not found"+id));
    }
//    @Override
//    @Transactional(readOnly=true)
//       public Page<Interview> searchInterviews(String interviewerName, Long candidateId, InterviewStatus status, Pageable pageable) {
//        Specification<Interview> spec=Specification.where(null);
//
//        if(candidateId!=null){
//            spec=spec.and((root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("candidateId"),candidateId));
//        }
//
//        if(status!=null){
//            spec=spec.and((root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("status"),status));
//        }
//
//        if(interviewerName!=null && !interviewerName.isBlank()){
//            List<InterviewerDto> matches=userServiceClient.searchInterviewers(interviewerName);
//            if(matches.isEmpty()){
//                return Page.empty(pageable);
//            }
//            Set<Long> ids=matches.stream().map(InterviewerDto::id).collect(Collectors.toSet());
//            spec=spec.and((root, query, criteriaBuilder) -> {
//                Join<Object,Object> join =root.join("interviewersIds");
//                return join.in(ids);
//
//        });
//            }
//        return interviewRepo.findAll(spec,pageable);
//    }
  @Override
@Transactional
  public Page<Interview> searchInterviews(String interviewerName, Long candidateId, InterviewStatus status, Pageable pageable) {

    List<Interview> allInterviews = interviewRepo.findAll();

    Stream<Interview> stream = allInterviews.stream();

    // Filter by candidateId
    if (candidateId != null) {
        stream = stream.filter(interview -> candidateId.equals(interview.getCandidateId()));
    }

    // Filter by status
    if (status != null) {
        stream = stream.filter(interview -> status.equals(interview.getStatus()));
    }

    // Filter by interviewerName (through external UserServiceClient)
    if (interviewerName != null && !interviewerName.isBlank()) {
        List<InterviewerDto> matches = userServiceClient.searchInterviewers(interviewerName);

        if (matches.isEmpty()) {
            return Page.empty(pageable);
        }

        Set<Long> ids = matches.stream()
                .map(InterviewerDto::id)
                .collect(Collectors.toSet());

        stream = stream.filter(interview ->
                interview.getInterviewerId() != null &&
                        interview.getInterviewerId().stream().anyMatch(ids::contains)
        );
    }

    List<Interview> filteredList = stream.collect(Collectors.toList());

    // Manual pagination
    int start = (int) pageable.getOffset();
    int end = Math.min(start + pageable.getPageSize(), filteredList.size());
    List<Interview> paginated = filteredList.subList(start, end);

    return new PageImpl<>(paginated, pageable, filteredList.size());
}


}
