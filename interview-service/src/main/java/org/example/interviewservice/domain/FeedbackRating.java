package org.example.interviewservice.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


public enum FeedbackRating {
    STRONG_REJECT,
    REJECT,
    NEUTRAL,
    ACCEPT,
    STRONG_ACCEPT
}
