package com.sprint.mission.discodeit.service.jcf;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.repository.ChannelRepository;
import com.sprint.mission.discodeit.repository.jcf.JCFChannelRepository;
import com.sprint.mission.discodeit.repository.jcf.JCFMessageRepository;
import com.sprint.mission.discodeit.repository.jcf.JCFUserRepository;
import com.sprint.mission.discodeit.service.MessageService;

import java.util.*;

public class JCFMessageService implements MessageService {

    JCFUserRepository jcfUserRepository;
    JCFChannelRepository jcfChannelRepository;
    JCFMessageRepository jcfMessageRepository = new JCFMessageRepository();

    public JCFMessageService(JCFUserRepository jcfUserRepository, JCFChannelRepository jcfChannelRepository){

        this.jcfUserRepository = jcfUserRepository;
        this.jcfChannelRepository = jcfChannelRepository;
    }

    @Override
    public Message create(String content, UUID channelId, UUID authorId) {
        jcfChannelRepository.findById(channelId)
                .orElseThrow(() -> new IllegalArgumentException("채널 조회 실패: Channel id=" + channelId));
        jcfUserRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("사용자 조회 실패: Author id=" + authorId));

        Message message = new Message(content, channelId, authorId);
        return jcfMessageRepository.save(message);
    }

    @Override
    public Message find(UUID messageId) {

        return jcfMessageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("메시지 조회 실패: id=" + messageId));
    }

    @Override
    public List<Message> findAll() {

        return new ArrayList<>(jcfMessageRepository.findAll());
    }

    @Override
    public Message update(UUID messageId, String content, UUID channelId) {
        Message message = find(messageId);
        jcfChannelRepository.findById(channelId)
                .orElseThrow(() -> new IllegalArgumentException("채널 조회 실패: id=" + channelId));
        message.update(content, channelId);

        return message;
    }

    @Override
    public void delete(UUID messageId) {

        find(messageId);
        jcfMessageRepository.deleteById(messageId);
    }
}
