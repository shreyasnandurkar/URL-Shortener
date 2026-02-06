package com.example.urlshortner.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "website_url")
@Getter
@NoArgsConstructor
public class WebsiteURL {
    @Id
    @Column(name = "redirected_url", unique = true, nullable = false)
    private String redirectedURL;

    @Column(name = "original_url", nullable = false)
    private String originalURL;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public WebsiteURL(String redirectedURL, String originalURL){
        this.redirectedURL = redirectedURL;
        this.originalURL = originalURL;
    }

    @PrePersist
    void createdAt(){
        createdAt = Instant.now();
    }
}
