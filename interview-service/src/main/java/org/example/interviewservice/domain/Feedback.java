package org.example.interviewservice.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.OffsetDateTime;
@Data
@Entity
@Table(name="feedbacks")
@AllArgsConstructor
@NoArgsConstructor
public class Feedback {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    private Long interviewId;
    private Long interviewerId;

    @Column(length=2000)
    private String comments;
    @Enumerated(EnumType.STRING)
    private FeedbackRating rating;

    private OffsetDateTime createdAt;


    public Feedback(Long id, OffsetDateTime createdAt) {
        this.id = id;
        this.createdAt = OffsetDateTime.now();
    }

}
