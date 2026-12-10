package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public class ReadStatus {

    /*
    사용자가 채널 별 마지막으로 메시지를 읽은 시간
    각 채널에 읽지 않은 메시지를 확인
    */

    // 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;
    private Instant updatedAt;

    private final UUID userId;
    private final UUID channelId;

    ReadStatus(UUID userId, UUID channelId){
        id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.userId = userId;
        this.channelId = channelId;
    }

}
