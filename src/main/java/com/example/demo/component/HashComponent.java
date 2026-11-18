package com.example.demo.component;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Component;

@Component
public class HashComponent {

    // 솔트 생성
    public String getSalt() {
        byte[] arr = new byte[16];
        new SecureRandom().nextBytes(arr);
        return Base64.getEncoder().encodeToString(arr);
    }

    // 해시 생성
    public String getHash(String source, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            md.update(salt.getBytes(StandardCharsets.UTF_8));
            md.update(source.getBytes(StandardCharsets.UTF_8));
            return String.format("%0128X", new BigInteger(1, md.digest()));
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    //
    public boolean verifyPassword(String rawPassword, String salt, String expectedHash) {
    	String actualHash = getHash(rawPassword, salt);
        System.out.println("[HashComponent] 비밀번호 검증 시작");
        System.out.println(" ├ 생성된 해시   : " + actualHash);
        System.out.println(" └ 기대되는 해시 : " + expectedHash);
        
        return actualHash != null && actualHash.equals(expectedHash);
    }

}
