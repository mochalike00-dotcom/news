package com.example.news.article;

import com.example.news.article.dto.ArticleListResponse;
import com.example.news.article.dto.ArticleRequest;
import com.example.news.article.dto.ArticleResponse;
import com.example.news.global.exception.ArticleNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArticleService {

    private final ArticleRepository articleRepository;

    // 전체 기사 조회
    public ArticleListResponse getArticles() {

        List<ArticleResponse> articles = articleRepository
                .findAll(Sort.by(Sort.Direction.DESC, "id"))
                .stream()
                .map(ArticleResponse::from)
                .toList();

        return new ArticleListResponse(articles, articles.size());
    }

    // 특정 기사 조회
    public ArticleResponse getArticle(Long id) {

        Article article = findArticle(id);

        return ArticleResponse.from(article);
    }

    // 기사 생성
    @Transactional
    public ArticleResponse createArticle(ArticleRequest request) {

        Article article = new Article(
                request.title(),
                request.content(),
                request.author(),
                request.category()
        );

        Article savedArticle = articleRepository.save(article);

        return ArticleResponse.from(savedArticle);
    }

    // 기사 수정
    @Transactional
    public ArticleResponse updateArticle(Long id, ArticleRequest request) {

        Article article = findArticle(id);

        article.update(
                request.title(),
                request.content(),
                request.author(),
                request.category()
        );

        return ArticleResponse.from(article);
    }

    // 기사 삭제
    @Transactional
    public void deleteArticle(Long id) {

        Article article = findArticle(id);

        articleRepository.delete(article);
    }

    // 기사 조회 공통 메서드
    private Article findArticle(Long id) {

        return articleRepository.findById(id)
                .orElseThrow(ArticleNotFoundException::new);
    }
}