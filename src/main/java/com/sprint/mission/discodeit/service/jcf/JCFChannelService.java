package com.sprint.mission.discodeit.service.jcf;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.ChannelType;
import com.sprint.mission.discodeit.repository.jcf.JCFChannelRepository;
import com.sprint.mission.discodeit.service.ChannelService;

import java.util.*;

public class JCFChannelService implements ChannelService {

    JCFChannelRepository jcfChannelRepository = new JCFChannelRepository();

    @Override
    public Channel create(ChannelType channelType, String channelName, String channelDesc) {

        Channel channel = new Channel(channelType, channelName, channelDesc);
        jcfChannelRepository.save(channel);

        return channel;
    }

    @Override
    public Channel find(UUID channelId) {

        return jcfChannelRepository.findById(channelId)
                .orElseThrow(() -> new IllegalArgumentException("채널 조회 실패: id=" + channelId));
    }

    @Override
    public List<Channel> findAll() {
        return new ArrayList<>(jcfChannelRepository.findAll());
    }

    @Override
    public Channel update(UUID channelId, ChannelType channelType, String channelName, String channelDesc) {
        Channel channel = find(channelId);
        channel.update(channelType, channelName, channelDesc);
        return channel;
    }

    @Override
    public void delete(UUID channelId) {
        find(channelId);
        jcfChannelRepository.deleteById(channelId);
    }
}
