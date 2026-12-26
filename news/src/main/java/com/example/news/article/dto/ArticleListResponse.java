package com.example.news.article.dto;

import java.util.List;

public record ArticleListResponse(
        List<ArticleResponse> articles,
        int total
) {
}