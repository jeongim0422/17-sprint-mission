package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.dto.UserStatusCreateRequest;
import com.sprint.mission.discodeit.entity.UserStatus;

public interface UserStatusService {

    public void create(UserStatusCreateRequest request);
    public void find();
    public void findAll();
    public void update();
    public void updateByUserId();
    public void delete();
}
