package com.example.collection.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.collection.model.Article;

@Repository
public interface ArticleRepository extends MongoRepository<Article, String> {
    
}
