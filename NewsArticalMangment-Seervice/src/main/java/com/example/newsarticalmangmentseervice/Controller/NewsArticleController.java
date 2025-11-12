package com.example.newsarticalmangmentseervice.Controller;

import com.example.newsarticalmangmentseervice.ApiResponse.ApiResponse;
import com.example.newsarticalmangmentseervice.Model.NewsArticle;
import com.example.newsarticalmangmentseervice.Service.NewsAreticleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {
    private final NewsAreticleService newsAreticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getNews(){
        return ResponseEntity.status(200).body(newsAreticleService.getNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNews(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        newsAreticleService.addNews(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("News added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNews(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated= newsAreticleService.updateNews(id,newsArticle);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("News updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("News not found"));



    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNews(@PathVariable String id){
        if(newsAreticleService.deleteNews(id)){
            return ResponseEntity.status(200).body(new ApiResponse("News has been deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("News not found"));

    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishNews(@PathVariable String id){
        if(!newsAreticleService.publishNews(id)){
            return ResponseEntity.status(404).body(new ApiResponse("News not found"));

        }
        return ResponseEntity.status(200).body(new ApiResponse("News have been published"));

    }

    @GetMapping("/allPublished")
    public ResponseEntity<?> getPublishedArticles() {
        return ResponseEntity.status(200).body(newsAreticleService.getPublishedArticles());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getArticlesByCategory(@PathVariable String category){
        ArrayList<NewsArticle> articles = newsAreticleService.getArticlesByCategory(category);

        if (articles.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No News found for this category"));
        }

        return ResponseEntity.status(200).body(articles);

    }


}
