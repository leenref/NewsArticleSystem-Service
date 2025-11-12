package com.example.newsarticalmangmentseervice.Model;

import jakarta.validation.constraints.AssertFalse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {
    @NotEmpty(message = "ID must be filled")
    private String id;

    @NotEmpty(message = "Title must be filled")
    @Size(max = 100, message = "Max length is 100 characters")
    private String title;

    @NotEmpty(message = "Author must be filled")
    @Size(min = 4, max = 20, message = "Author name must be between 4 and 20 characters")
    private String author;


    @NotEmpty(message = "Content must be filled")
    @Size(min = 200, message = "Content must be more than 200 characters")
    private String content;

    @NotEmpty(message = "Category must be filled")
    @Pattern(regexp = "(?i)^(politics|sports|technology)$")
    private String category;

    @NotEmpty(message = "Image url cannot be empty")
    private String imageUrl;

    @AssertFalse
    private boolean isPublished;

    private LocalDate publishDate;

}
