package com.sprk.student_microservice.dto;


import lombok.AllArgsConstructor;
import com.sprk.student_microservice.entity.StatusReview;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDto {
    private String review;
    private StatusReview status;
}
