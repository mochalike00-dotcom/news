package com.example.news.article.dto;

import com.example.news.article.Article;

import java.time.LocalDateTime;

public record ArticleResponse(
        Long id,
        String title,
        String content,
        String author,
        String category,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static ArticleResponse from(Article article) {
        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getAuthor(),
                article.getCategory(),
                article.getCreatedAt(),
                article.getUpdatedAt()
        );
    }
}