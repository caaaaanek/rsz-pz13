package com.ua.moviestore.web.dto;

// вхідний DTO для створення/оновлення — без id і createdAt (їх задає сервер)
public record ReviewRequest(Long movieId, String author, Integer rating,
                            String title, String text) {
}
