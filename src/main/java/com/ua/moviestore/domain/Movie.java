package com.ua.moviestore.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    private Long id;

    private String title;

    private String director;

    private BigDecimal price;

    private Integer year;

    private Integer durationMinutes;

    private String posterUrl;

    private String description;

    private String genre;

    private Double rating;
}
