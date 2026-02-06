package com.example.urlshortner.repository;

import com.example.urlshortner.entity.WebsiteURL;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlRepository extends JpaRepository<WebsiteURL, String> {

}
