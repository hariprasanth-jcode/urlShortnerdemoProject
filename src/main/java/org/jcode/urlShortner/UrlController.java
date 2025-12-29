package org.jcode.urlShortner;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UrlController {

	@Autowired
	private ShortUrlService service;
	
	@PostMapping("/url") 
	public String shorten(@RequestBody ShortUrl url) {
		String code=service.shortenUrl(url.getOriginalUrl());
	    return "http://localhost:9999/u/"+code;
	}
	
	@GetMapping("/u/{code}")
	public ResponseEntity<Void> redirect(@PathVariable String code) {
		String url=service.getOriginalUrl(code);
		return ResponseEntity
				.status(HttpStatus.FOUND)
				.location(URI.create(url)).build();
	}
	
}
