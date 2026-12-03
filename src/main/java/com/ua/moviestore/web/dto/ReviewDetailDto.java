package com.ua.moviestore.web.dto;

import java.time.LocalDateTime;

public record ReviewDetailDto(Long id, Long movieId, String author, Integer rating,
                              String title, String text, LocalDateTime createdAt) {
}
