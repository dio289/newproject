package com.manufacture.ops.common.security;

import com.manufacture.ops.common.constant.SecurityConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Component
public class JwtTokenProvider {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expire-seconds:86400}")
    private long expireSeconds;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public String createToken(UserPrincipal principal) {
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(principal.getUsername())
                .claim(SecurityConstants.CLAIM_USER_ID, principal.getUserId())
                .claim(SecurityConstants.CLAIM_USERNAME, principal.getUsername())
                .claim(SecurityConstants.CLAIM_AUTHORITIES, principal.getAuthorities())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(expireSeconds)))
                .signWith(secretKey)
                .compact();
    }

    public UserPrincipal parseToken(String token) {
        Claims claims = Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
        Object claim = claims.get(SecurityConstants.CLAIM_AUTHORITIES);
        List<String> authorities = List.of();
        if (claim instanceof List) {
            authorities = ((List<?>) claim).stream().map(String::valueOf).collect(java.util.stream.Collectors.toList());
        }
        return new UserPrincipal(
                ((Number) claims.get(SecurityConstants.CLAIM_USER_ID)).longValue(),
                claims.get(SecurityConstants.CLAIM_USERNAME, String.class),
                claims.get(SecurityConstants.CLAIM_USERNAME, String.class),
                authorities
        );
    }
}




