package com.example.news.article.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ArticleRequest(

        @NotBlank(message = "title은 공백일 수 없습니다.")
        @Size(max = 100, message = "title은 최대 100자까지 입력할 수 있습니다.")
        String title,

        @NotBlank(message = "content는 공백일 수 없습니다.")
        @Size(max = 5000, message = "content는 최대 5000자까지 입력할 수 있습니다.")
        String content,

        @NotBlank(message = "author는 공백일 수 없습니다.")
        @Size(max = 30, message = "author는 최대 30자까지 입력할 수 있습니다.")
        String author,

        @NotBlank(message = "category는 필수입니다.")
        @Pattern(
                regexp = "TECH|SOCIETY|CULTURE",
                message = "category는 TECH, SOCIETY, CULTURE 중 하나여야 합니다."
        )
        String category

) {
}