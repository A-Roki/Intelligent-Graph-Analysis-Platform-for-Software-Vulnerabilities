package entity;


import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
 
import javax.crypto.SecretKey;
import javax.servlet.http.Cookie;

import com.alibaba.fastjson2.JSONObject;

import java.security.Key;
import java.util.Date;

public class JWTUtil {
	
	// 密钥字符串 **机密
    private static final String KEY = System.getenv("JWT_SECRET_BASE64");
    // 失效的时间 (当前时间 + millDate)  单位毫秒
    private static long millDate = 60 * 60 * 1000;
 
    /**
     * 使用密钥进行加密
     */
    public static String GenerateJWT(String Subject){
        // 把当前的时间当作生效时间
        Date currentDate = new Date();
        // 失效时间
        Date expirationDate = new Date(currentDate.getTime() + millDate);
        // 转换密钥字符串为Key
        SecretKey secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(KEY));
        // 通过下面的方法进行加密，返回值就是根据密钥加密后的字符串
        String token = Jwts.builder().
                setSubject(Subject).
                setIssuedAt(currentDate). // 生效时间
                setExpiration(expirationDate). // 失效时间
                signWith(secretKey). // 设置密钥
                compact();
        return token;
    }
 
    /**
     * 校验token  获取参数对应的map
     */
    public static Claims getClaims(String token){
        // 按照指定的密钥解析token
        try {
            Jws<Claims> claimsJws = Jwts.parserBuilder().  //解析器
                    setSigningKey(KEY).   //指定密钥
                    build().parseClaimsJws(token);
            return claimsJws.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
 
 
    /**
     * 校验token 获取uid
     */
    public static String getUid(String token){
        // 按照指定的密钥解析token
        try {
            Jws<Claims> claimsJws = Jwts.parserBuilder().  //解析器
                    setSigningKey(KEY).   //指定密钥
                    build().parseClaimsJws(token);
            return (String) claimsJws.getBody().get("uid");
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
 
    }
    
//    
//    public static String getTokenUser(String token){
//        // 按照指定的密钥解析token
//        try {
//            Jws<Claims> claimsJws = Jwts.parserBuilder().  //解析器
//                    setSigningKey(KEY).   //指定密钥
//                    build().parseClaimsJws(token);
//            return (String) claimsJws.getBody().get("sub");
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e;
//        }
// 
//    }
    
    public static String getTokenUser(String token)
    {
    	Jws<Claims> jws;
    	JSONObject TokenUser = new JSONObject();

    	try {
    	    jws = Jwts.parserBuilder()  // (1)
    	    .setSigningKey(KEY)         // (2)
    	    .build()                    // (3)
    	    .parseClaimsJws(token); // (4)
    	    
    	    TokenUser.put("ReturnCode", "VALID");
    	    TokenUser.put("sysID", (String) jws.getBody().get("sub"));
    	    TokenUser.put("exp", jws.getBody().get("exp"));
    	}
    	catch (JwtException ex) {       // (5)
    		TokenUser.put("ReturnCode", "INVALID");
    	    // we *cannot* use the JWT as intended by its creator
    	}
    	
    	return TokenUser.toJSONString();
    }
    
    public static String CookieToUser(Cookie[] cookies)
    {
    	Jws<Claims> jws;
    	String sysID = null;
    	
    	try {

        	for (Cookie cookie : cookies) {
    			if (cookie.getName().equals("AuthToken")) {
    				jws = Jwts.parserBuilder()
    			    	    .setSigningKey(KEY)
    			    	    .build()
    			    	    .parseClaimsJws(cookie.getValue());
    				sysID = (String) jws.getBody().get("sub");
    			}
    		}
    	}
    	catch (JwtException ex) {
    		sysID = null;
    	    // we *cannot* use the JWT as intended by its creator
    	}
    	return sysID;
    }
 
 
    /**
     * 生成密钥
     * 返回密钥的字符串类型
     */
    public static String generateKey() {
        // 生成密钥  参数中是指定的算法，生成符合该算法长度的密钥  32字节
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String secretKey = Encoders.BASE64.encode(key.getEncoded());
        return secretKey;
    }
 }
