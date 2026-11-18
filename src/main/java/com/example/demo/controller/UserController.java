package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import javax.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;
    ////////////////////////////////////// [로그인/로그아웃 관련] //////////////////////////////////////

    @GetMapping("/login")
    public String showLoginPage() {
    	System.out.println("UserController로그인 페이지 진입" );
        return "auth/login";
    }

    @PostMapping("/auth/login")
    public String doLogin(@RequestParam String userId, @RequestParam String password, HttpSession session) {
    	System.out.println("[UserController] 로그인 요청됨 - 입력 userId: " + userId + ", 입력 password: " + password);

    	User user = userService.login(userId, password);
        if (user == null) {
        	 System.out.println("[UserController] 로그인 실패 - 존재하지 않거나 비밀번호 불일치");
            return "redirect:/login";
        }
        System.out.println("[UserController] 로그인 성공");
        System.out.println(" ├ userId        : " + user.getUserId());
        System.out.println(" ├ passwordHash  : " + user.getPasswordHash());
        System.out.println(" └ passwordSalt  : " + user.getPasswordSalt());
        session.setAttribute("loginUser", user);
        return "/main/main"; // 로그인 성공 시 메인 페이지로 이동
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
    	System.out.println("[UserController] 로그아웃 시도");
        session.invalidate();
        return "redirect:/login";
    }

    ////////////////////////////////////// [회원가입 관련] //////////////////////////////////////

    @GetMapping("/signup")
    public String showSignupPage() {
        System.out.println("웹페이지 : signup");
        return "auth/signup";
    }

    @PostMapping("auth/signup")
    public String signup(User user) {
    	System.out.println("UserController : 회원가입 시작");
    	boolean result = userService.signupUser(user);
        System.out.println("UserController : 회원가입 결과 " + result);
        return result ? "auth/login" : "auth/signup";
    }

    @PostMapping("auth/check-username")
    @ResponseBody
    public boolean checkUsername(@RequestParam String userId) {
        System.out.println("아이디 중복 확인 요청 - 아이디: " + userId);
        boolean available = userService.isUsernameAvailable(userId);
        System.out.println(available ? "사용 가능" : "이미 존재");
        return available;
    }

    @PostMapping("auth/send-email-code")
    @ResponseBody
    public void sendEmailVerification(@RequestParam String email, HttpSession session) {
        System.out.println("이메일 인증 요청 - 이메일: " + email);
        String code = userService.sendVerificationCode(email);
        session.setAttribute("emailCode", code);
        session.setMaxInactiveInterval(180);
    }

    @PostMapping("auth/verify-email-code")
    @ResponseBody
    public String verifyEmailCode(@RequestParam String code, HttpSession session) {
        String savedCode = (String) session.getAttribute("emailCode");
        System.out.println("세션 인증코드: " + savedCode + " / 입력 코드: " + code);
        return (savedCode != null && savedCode.equals(code)) ? "success" : "fail";
    }

////////////////////////////////////// [기타 페이지] //////////////////////////////////////

    @GetMapping("/auth/firstmyteam")
    public String showFirstMyTeam() {
        System.out.println("웹페이지 : firstmyteam");
        return "auth/firstmyteam";
    }
//////////////////////////////////////[ID/PW찾기] //////////////////////////////////////

    @Controller  // RestController → Controller 로 변경!
    @RequestMapping("/auth")
    public class FindInfoController {

        @GetMapping("/findmyinfo")
        public String showfindmyinfo() {
            System.out.println("usercontroller : findmyinfo");
            return "auth/findmyinfo";
        }

        @PostMapping("/find-id")
        @ResponseBody
        public Map<String, Object> findId(@RequestBody Map<String, String> request) {
            String userName = request.get("name");
            String phoneNumber = request.get("phone");
            return userService.findUserIdByNameAndPhone(userName, phoneNumber);
        }

        @PostMapping("/find-password")
        @ResponseBody
        public Map<String, Object> findPassword(@RequestBody Map<String, String> request) {
            String userId = request.get("userId");
            String name = request.get("name");
            String phone = request.get("phone");
            String email = request.get("email");
            return userService.resetPasswordAndSendEmail(userId, name, phone, email);
        }
    }
}
///////////////////////////////////////////////////////////////////////////////////////////
