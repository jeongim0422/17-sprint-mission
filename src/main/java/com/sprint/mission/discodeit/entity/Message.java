package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.io.Serializable;
import java.util.UUID;

@Getter
public class Message implements Serializable {

    private static final long serialVersionUID = 1L;
    // 도메인 공통 필드
    private final UUID id;
    private final Long createdAt;
    private Long updatedAt;

    // Message 만의 필드
    private String content;
    private UUID channelId;
    private final UUID authorId;

    public Message(String content, UUID channelId, UUID userId){
        id = UUID.randomUUID();
        createdAt = System.currentTimeMillis();
        this.content = content;
        this.channelId = channelId;
        authorId = userId;
    }

    public void update(String content, UUID channelId){
        this.content = content;
        this.channelId = channelId;
        updatedAt = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", content='" + content +
                "', channelId=" + channelId +
                ", authorId=" + authorId +
                '}';
    }
}
