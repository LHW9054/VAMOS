package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUserId(String userId); // 아이디 중복 확인
    User findByUserId(String userId);  // 로그인용
    User findByUserNameAndPhoneNumber(String userName, String phoneNumber);//아이디 비번 찾기용

}
