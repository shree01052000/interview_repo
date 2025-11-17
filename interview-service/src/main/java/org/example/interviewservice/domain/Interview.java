package org.example.interviewservice.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;


import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name="interviews")
@Data
@AllArgsConstructor
public class Interview {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @NotNull
    private Long id;
    private Long candidateId;

    @ElementCollection
    @CollectionTable(name="interview_interviewers_id",joinColumns = @JoinColumn(name="interview_id"))
    @Column(name="interviewer_id")
    private List<Long> interviewerId;

    private OffsetDateTime scheduledAt;
    private Integer durationMinutes;

    @Enumerated(EnumType.STRING)
    private InterviewStatus status;

    public Interview() {
        this.id = id;
    }
}
