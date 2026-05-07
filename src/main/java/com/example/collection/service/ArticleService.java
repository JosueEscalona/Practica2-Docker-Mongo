package com.example.collection.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.collection.model.Article;
import com.example.collection.repository.ArticleRepository;

@Service
public class ArticleService {
    @Autowired
	private ArticleRepository repo;
    @Autowired
	private MongoTemplate mongoTemplate;

    public List<Article> getAll() {
		return repo.findAll();
	}

    public Iterable<Article> searchByName(@PathVariable String name) {
        Query query = new Query();
		query.addCriteria(Criteria.where("name").regex("^"+name));
        List<Article> resources = mongoTemplate.find(query, Article.class);
		return resources;
    }
}
