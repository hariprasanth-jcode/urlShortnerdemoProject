package org.jcode.urlShortner;

import java.util.Random;

public class UrlUtil {

	private static final String code="qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM1234567890";
	
	public static String generateShortCode() {
		StringBuilder sb=new StringBuilder();
		Random random=new Random();
		
		for(int i=0;i<6;i++) {
			sb.append(code.charAt(random.nextInt(code.length())));
		}
		return sb.toString();
	}
}
