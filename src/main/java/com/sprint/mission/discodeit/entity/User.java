package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

@Getter
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    // 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;
    private Instant updatedAt;

    // User 만의 필드
    private String userName;
    private String email;
    private String password;

    public User(String userName, String email, String password){
        id = UUID.randomUUID();
        createdAt = Instant.now();
        this.userName = userName;
        this.email = email;
        this.password = password;
    }

    public void update(String userName, String email, String password){
        this.userName = userName;
        this.email = email;
        this.password = password;
        updatedAt = Instant.now();
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName +
                "', email='" + email +
                "'}";
    }
}
