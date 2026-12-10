package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.dto.BinaryContentCreateRequest;
import com.sprint.mission.discodeit.dto.UserCreateRequest;
import com.sprint.mission.discodeit.entity.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {

    User create(UserCreateRequest userRequest,
                Optional<BinaryContentCreateRequest> binaryContent);
    User find(UUID userId);
    List<User> findAll();
    User update(UUID userId, String userName, String email, String password);
    void delete(UUID userId);

}
