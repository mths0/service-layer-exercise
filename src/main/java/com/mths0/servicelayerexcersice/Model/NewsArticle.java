package com.mths0.servicelayerexcersice.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotBlank(message = "id is required")
    private String id;

    @NotBlank(message = "title is required")
    @Size(max = 100, message = "title should be at most 100 character")
    private String title;

    @NotBlank(message = "author is required")
    @Size(min = 4, max = 20, message = "author should be between 4 and 20 character")
    private String author;

    @NotBlank(message = "content is required")
    @Size(max = 200, message = "content should be at most 200 character")
    private String content;

    @NotBlank(message = "category is required")
    @Pattern(regexp = "^politics|sports|technology$", message = "category should eather politics, sports or technology.")
    private String category;

    @NotBlank(message = "image url is required")
    private String imageUrl;

    @NotNull(message = "isPublished url is required")
    private boolean isPublished;

    @NotNull(message = "publishDate is required")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime publishDate;
}
