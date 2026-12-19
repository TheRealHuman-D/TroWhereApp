package com.therealhuman.dev.trowhere.entity;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "Review")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "review_title", columnDefinition = "", nullable = false)
    private String reviewTitle;

    @Column(name = "review_content", columnDefinition = "", nullable = false)
    private String reviewContent;

    @Column(name = "review_resouces", columnDefinition = "", nullable = true)
    private UUID reviewRescouces;

}
