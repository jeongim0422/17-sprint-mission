package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Getter
public class UserStatus {

    /*
    사용자 별 마지막으로 확인된 접속 시간을 표현
    사용자의 온라인 상태를 확인
    */

    // 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;
    private Instant updatedAt;

    private final UUID userId;

    public UserStatus(UUID userId){
        id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.userId = userId;
    }

    public boolean isOnline(){
        Instant now = Instant.now();

        if (updatedAt.isBefore(now)) {
            return Duration.between(updatedAt, now).toMinutes() <= 5;
        }
        return false;
    }
}
