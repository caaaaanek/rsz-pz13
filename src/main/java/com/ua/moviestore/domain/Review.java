package com.ua.moviestore.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    private Long id;

    private Long movieId;

    private String author;

    private Integer rating;

    private String title;

    private String text;

    private LocalDateTime createdAt;
}
