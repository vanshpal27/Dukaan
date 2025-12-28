package com.pro.Dukaan.Springbootmajor1.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtHelper {


   public  static  final  long  TOKEN_VALIDITY = 10*60*60*1000;
     @Value("${user.secrate.key}")
    String SECRETE_KEY ;

   public  String getUsernameFromToken(String token)
   {

       return  getClaimsFromToken(token,Claims::getSubject);
   }

    private <T> T getClaimsFromToken( String token,Function<Claims,T> claimsResolver){
       Claims claims = getAllClaimsFromToken(token);
       return  claimsResolver.apply(claims);
    }

    private Claims getAllClaimsFromToken(String token) {

         // latest code
//       SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS512 ;
//       SecretKey secretKey =  new SecretKeySpec(SECRETE_KEY.getBytes(),signatureAlgorithm.getJcaName());
//       return Jwts.parser().verifyWith(secretKey).build().parseClaimsJws(token).getPayload();

        return  Jwts.parser().setSigningKey(SECRETE_KEY).build().parseClaimsJws(token).getPayload();
    }

    public  boolean isTokenExpired( String token)
    {
        final Date date = getExpireDateFrom(token);
        return date.before(date);
    }


    private Date getExpireDateFrom(String token) {
       return getClaimsFromToken(token,Claims :: getExpiration);
    }

    public  String generateToken(UserDetails userDetails)
    {
        Map<String,Object> claims = new HashMap<>();
        return  doGenerateToken(claims,userDetails.getUsername());
    }

    private String doGenerateToken(Map<String, Object> claims, String subject) {
         // move this to wherever you initialize your config

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setExpiration(new Date(System.currentTimeMillis() + TOKEN_VALIDITY))
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .signWith(SignatureAlgorithm.HS512,SECRETE_KEY)
                .compact();
    }


}
