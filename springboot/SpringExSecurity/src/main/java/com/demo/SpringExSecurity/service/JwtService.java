package com.demo.SpringExSecurity.service;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;
import com.demo.SpringExSecurity.repository.StudentRepo;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
@Service
public class JwtService {
	private String secretKey="";
	@Autowired 
	StudentRepo sr;
	@Autowired
	AuthenticationManager am;
	public JwtService() {
		  try {
			KeyGenerator keyGenerator= KeyGenerator.getInstance("HmacSHA256");
			SecretKey sk=keyGenerator.generateKey();
			secretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
		  } catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		  }
	}    
	 
	public String genarateToken(String username) {
		Map<String,Object> claims=new HashMap<>();
		return Jwts.builder()
				.claims()
				.add(claims)    
				.subject(username)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+60*60*10))
				.and()
				.signWith(getKey())
				.compact(); 
	}
	
	private Key getKey() {
		byte[] keyBytes=Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}
}