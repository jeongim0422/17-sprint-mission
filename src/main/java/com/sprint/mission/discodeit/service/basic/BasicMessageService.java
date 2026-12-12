package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.dto.BinaryContentCreateRequest;
import com.sprint.mission.discodeit.dto.MessageCreateRequest;
import com.sprint.mission.discodeit.dto.MessageDto;
import com.sprint.mission.discodeit.entity.BinaryContent;
import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.repository.ChannelRepository;
import com.sprint.mission.discodeit.repository.MessageRepository;
import com.sprint.mission.discodeit.repository.UserRepository;
import com.sprint.mission.discodeit.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class BasicMessageService implements MessageService {

    private final MessageRepository messageRepository;
    private final ChannelRepository channelRepository;
    private final UserRepository userRepository;

    @Override
    public MessageDto create(MessageCreateRequest request, List<BinaryContentCreateRequest> attachments) {
        // 1. 채널과 작성자 존재 여부 확인
        if (!channelRepository.existsById(request.channelId())){
            throw new IllegalArgumentException("채널을 찾을 수 없습니다: id=" + request.channelId());
        }
        if (!userRepository.existsById(request.authorId())){
            throw new IllegalArgumentException("사용자를 찾을 수 없습니다: id=" + request.authorId());
        }
        List<UUID> attachmentIds = new ArrayList<>();
        // 2. 첨부 파일들을 하나씩 BinaryContent 로 저장해 id 를 리스트에 모음
        for (BinaryContentCreateRequest attachement : attachments){

            BinaryContent content = new BinaryContent(attachement.fileName(),
                    attachement.contentType(), attachement.bytes());
            attachmentIds.add(content.getId());
        }
        Message message = new Message(request.content(), request.channelId(), request.authorId(),
                attachmentIds);

        return toDto(message);
    }

    @Override
    public MessageDto find(UUID messageId) {
        return toDto(findMessage(messageId));
    }

    @Override
    public List<MessageDto> findAllByChannelId(UUID channelId) {
        return messageRepository.findAllByChannelId(channelId).stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public MessageDto update(UUID messageId, String content, UUID channelId) {
        return null;
    }

    @Override
    public void delete(UUID messageId) {
        Message message = messageRepository.deleteById(messageId);
        if (message == null)
            throw new IllegalArgumentException("메시지를 찾을 수 없습니다. id=" + messageId);
    }

    @Override
    public Message findMessage(UUID messageId) {
        return messageRepository.findById(messageId)
                .orElseThrow(() -> new NoSuchElementException("메시지를 찾을 수 없습니다. id=" + messageId));
    }

    public MessageDto toDto(Message message){

        return new MessageDto(message.getId(), message.getCreatedAt(),
                message.getUpdatedAt(), message.getContent(), message.getChannelId(),
                message.getAuthorId(), message.getAttachmentIds());
    }
}
