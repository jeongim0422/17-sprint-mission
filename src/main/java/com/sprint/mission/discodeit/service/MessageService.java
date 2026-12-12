package com.sprint.mission.discodeit.service;


import com.sprint.mission.discodeit.dto.BinaryContentCreateRequest;
import com.sprint.mission.discodeit.dto.MessageCreateRequest;
import com.sprint.mission.discodeit.dto.MessageDto;
import com.sprint.mission.discodeit.entity.Message;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MessageService {
    MessageDto create(MessageCreateRequest request, List<BinaryContentCreateRequest> attachments);
    Message find(UUID messageId);
    List<Message> findAll();
    Message update(UUID messageId, String content, UUID channelId);
    void delete(UUID messageId);
}
