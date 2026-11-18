package com.example.demo.entity;

import javax.persistence.*;

@Entity
@Table(name = "users")  // 테이블 이름을 명시적으로 설정
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_idx_seq")
    @SequenceGenerator(name = "user_idx_seq", sequenceName = "user_idx_seq", allocationSize = 1)
    private long userIdx;
    private String userId;
    private String userName;
    private String passwordHash;
    private String passwordSalt;
    private String email;
    private String phoneNumber;
    private String joinConfirm = "N";

    @ManyToOne
    @JoinColumn(name = "favorite_team_id")  // 외래키 컬럼명
    private Team favoriteTeam;

    // Getter and Setter 추가
    public long getUserIdx() {
        return userIdx;
    }

    public void setUserIdx(long userIdx) {
        this.userIdx = userIdx;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }

    public void setPasswordSalt(String passwordSalt) {
        this.passwordSalt = passwordSalt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getJoinConfirm() {
        return joinConfirm;
    }

    public void setJoinConfirm(String joinConfirm) {
        this.joinConfirm = joinConfirm;
    }

    public Team getFavoriteTeam() {
        return favoriteTeam;
    }

    public void setFavoriteTeam(Team favoriteTeam) {
        this.favoriteTeam = favoriteTeam;
    }
}
