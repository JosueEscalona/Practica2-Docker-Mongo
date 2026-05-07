package com.example.collection.controller;

import org.springframework.beans.factory.annotation.Autowired;
/*import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;*/
import org.springframework.web.bind.annotation.GetMapping;
/*import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;*/
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.collection.service.ArticleService;
import com.example.collection.model.Article;

@RestController
@RequestMapping("articles")
public class ArticleController {

    @Autowired
	private ArticleService service;
	
	@GetMapping()
	public Iterable<Article> getAll() {
		return service.getAll();
	}
}
