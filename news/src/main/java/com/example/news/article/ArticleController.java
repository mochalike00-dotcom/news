package com.example.news.article;

import com.example.news.article.dto.ArticleListResponse;
import com.example.news.article.dto.ArticleRequest;
import com.example.news.article.dto.ArticleResponse;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleService articleService;

    // 전체 기사 조회
    @GetMapping
    public ResponseEntity<ArticleListResponse> getArticles() {

        return ResponseEntity.ok(articleService.getArticles());
    }

    // 특정 기사 조회
    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> getArticle(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(articleService.getArticle(id));
    }

    // 기사 생성
    @PostMapping
    public ResponseEntity<ArticleResponse> createArticle(
            @Valid @RequestBody ArticleRequest request
    ) {

        ArticleResponse response = articleService.createArticle(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // 기사 수정
    @PutMapping("/{id}")
    public ResponseEntity<ArticleResponse> updateArticle(
            @PathVariable Long id,
            @Valid @RequestBody ArticleRequest request
    ) {

        ArticleResponse response = articleService.updateArticle(id, request);

        return ResponseEntity.ok(response);
    }

    // 기사 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(
            @PathVariable Long id
    ) {

        articleService.deleteArticle(id);

        return ResponseEntity.noContent().build();
    }
}