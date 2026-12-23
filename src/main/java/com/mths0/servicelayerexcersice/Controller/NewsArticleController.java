package com.mths0.servicelayerexcersice.Controller;

import com.mths0.servicelayerexcersice.Api.ApiResponse;
import com.mths0.servicelayerexcersice.Model.NewsArticle;
import com.mths0.servicelayerexcersice.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping
    public ResponseEntity<?> getNewsArticles() {
        return ResponseEntity.status(HttpStatus.OK).body(newsArticleService.getNewsArticles());
    }

    @PostMapping("/create")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }
        newsArticleService.addNewsArticle(newsArticle);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("News Article was created successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id, @Valid @RequestBody NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }
        if (newsArticleService.updateNewsArticle(id, newsArticle)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("News Article was updated successfully"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("News Article was not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id) {
        if (newsArticleService.deleteNewsArticle(id)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("News Article was deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("News Article was not found"));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable String id) {
        int publishResult = newsArticleService.publishNewsArticle(id);

        if (publishResult == -1) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("News Article was not found"));
        } else if (publishResult == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("News Article is already published"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("News Article was published successfully"));
    }

    @GetMapping("/get-published")
    public ResponseEntity<?> getPublishedNewsArticles() {
        ArrayList<NewsArticle> newsArticles = newsArticleService.getPublishedNewsArticles();
        if (newsArticles.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("There are no published news Articles"));

        }
        return ResponseEntity.status(HttpStatus.OK).body(newsArticles);
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getPublishedNewsArticlesByCategory(@PathVariable String category) {
        ArrayList<NewsArticle> newsArticles = newsArticleService.getPublishedNewsArticlesByCategory(category);

        if (newsArticles.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("There are no news Articles in this category"));

        }
        return ResponseEntity.status(HttpStatus.OK).body(newsArticles);
    }

}
