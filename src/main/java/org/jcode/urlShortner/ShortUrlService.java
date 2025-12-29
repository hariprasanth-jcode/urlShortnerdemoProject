package org.jcode.urlShortner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShortUrlService {

	@Autowired
	private ShortUrlRepository repository;
	
	public String shortenUrl(String url) {
		String code=UrlUtil.generateShortCode();
		ShortUrl shortUrl=new ShortUrl();
		System.out.println(url);
		shortUrl.setOriginalUrl(url);
		shortUrl.setShortCode(code);
		
		repository.save(shortUrl);
		return code;
	}
	
	public String getOriginalUrl(String code) {
		return repository
				.findByShortCode(code)
				.orElseThrow(
						()->
						new RuntimeException("Url Not found"))
				.getOriginalUrl();
	}
}
