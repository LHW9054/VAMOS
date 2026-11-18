package com.example.demo.service;

import com.example.demo.component.HashComponent;
import com.example.demo.component.MailComponent;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;


@Service
public class UserService {
	
	@Autowired
	private MailComponent mailComponent;
	
    private final HashComponent hashComponent;
    private final UserRepository userRepository;
    private final JavaMailSender mailSender;

    @Autowired
    public UserService(HashComponent hashComponent,
                       UserRepository userRepository,
                       JavaMailSender mailSender) {
        this.hashComponent = hashComponent;
        this.userRepository = userRepository;
        this.mailSender = mailSender;
    }
    
    public User login(String userId, String password) {
        System.out.println("[UserService] 로그인 로직 시작 - userId: " + userId);
        User user = userRepository.findByUserId(userId);
        if (user == null) {
            System.out.println("[UserService] 사용자 없음");
            return null;
        }
        boolean passwordMatch = checkPassword(password, user.getPasswordHash(), user.getPasswordSalt());
        if (!passwordMatch) {
            System.out.println("[UserService] 비밀번호 불일치");
            return null;
        }
        System.out.println("[UserService] 비밀번호 일치 - 로그인 성공");
        return user;
    }

    // 아이디 중복 확인
    public boolean isUsernameAvailable(String userId) {
        return !userRepository.existsByUserId(userId);
    }
    
    // 인증번호 송신
    public String sendVerificationCode(String email) {
        String code = mailComponent.createVerificationCode(6); // 인증코드 생성
        HashMap<String, String> param = new HashMap<>();
        param.put("receiver", email); // 받는사람
        param.put("subject", "[VAMOS] 이메일 인증 코드입니다."); // 제목
        param.put("content", code); // mailForm.html에서 %s 자리
        int result = mailComponent.sendMimeMessage(param);
        if (result == 1) {
        	System.out.println("UserService : 이메일 전송에 성공했습니다");
        } else {
            System.out.println("UserService : 이메일 전송에 실패했습니다.");
        }
        return code; // 세션 저장용
    }
    
    //회원가입
    public boolean signupUser(User user) {
        try {
            String rawPassword = user.getPasswordHash(); // 평문 입력
            String salt = hashComponent.getSalt();
            String hashedPassword = hashComponent.getHash(rawPassword, salt);
            user.setPasswordSalt(salt);
            user.setPasswordHash(hashedPassword);
            user.setJoinConfirm("Y");
            System.out.println("Before save: userIdx = " + user.getUserIdx());
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean checkPassword(String rawPassword, String storedHash, String storedSalt) {
        System.out.println("[UserService] checkPassword 호출");
        System.out.println(" ├ rawPassword : " + rawPassword);
        System.out.println(" ├ storedSalt  : " + storedSalt);
        System.out.println(" └ storedHash  : " + storedHash);

        boolean result = hashComponent.verifyPassword(rawPassword, storedSalt, storedHash);

        System.out.println("[UserService] 비밀번호 일치 여부 : " + result);
        return result;
    }

    // 비밀번호 해시화
    public String encodePassword(String rawPassword) {
        String salt = hashComponent.getSalt();
        return hashComponent.getHash(rawPassword, salt);
    }
/////////////////////////////////////////////////////////////////////////////////////////////////
    
    public Map<String, Object> findUserIdByNameAndPhone(String userName, String phoneNumber) {
        Map<String, Object> result = new HashMap<>();
        User user = userRepository.findByUserNameAndPhoneNumber(userName, phoneNumber);
        if (user != null) {
            result.put("success", true);
            result.put("userId", user.getUserId());
        } else {
            result.put("success", false);
        }
        return result;
    }

    public Map<String, Object> resetPasswordAndSendEmail(String userId, String name, String phone, String email) {
        Map<String, Object> result = new HashMap<>();
        User user = userRepository.findByUserId(userId);
        if (user != null &&
            user.getUserName().equals(name) &&
            user.getPhoneNumber().equals(phone) &&
            user.getEmail().equals(email)) {
            // 임시 비밀번호 생성, 해시 처리 및 메일 전송
            String tempPw = generateTempPassword();
            String salt = hashComponent.getSalt();
            String hashedPw = hashComponent.getHash(tempPw, salt);

            user.setPasswordSalt(salt);
            user.setPasswordHash(hashedPw);
            userRepository.save(user);

            Map<String, String> param = new HashMap<>();
            param.put("subject", "[VAMOS] 임시 비밀번호 입니다."); // 제목
            param.put("email", user.getEmail());
            param.put("userpw", tempPw);
            mailComponent.sendPwMessage(new HashMap<>(param));

            result.put("success", true);
        } else {
            result.put("success", false);
        }
        return result;
    }

    private String generateTempPassword() {
        return UUID.randomUUID().toString().substring(0, 8);  // 8자리 임시 비밀번호
    }
/////////////////////////////////////////////////////////////////////////////////////////////////
}
