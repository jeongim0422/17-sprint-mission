package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.dto.ReadStatusCreateRequest;
import com.sprint.mission.discodeit.entity.ReadStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReadStatusService {

    public ReadStatus create(ReadStatusCreateRequest request);
    public void find(UUID id);
    public List<ReadStatus> findAllByUserId(UUID userId);
    public void update(ReadStatusCreateRequest request);
    public void delete(UUID id);
}
