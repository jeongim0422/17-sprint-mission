package com.sprint.mission.discodeit.service.jcf;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.repository.jcf.JCFUserRepository;
import com.sprint.mission.discodeit.service.UserService;

import java.util.*;

public class JCFUserService implements UserService {

    JCFUserRepository jcfUserRepository = new JCFUserRepository();

    @Override
    public User create(String userName, String email, String password) {

        User user = new User(userName, email, password);
        jcfUserRepository.save(user);

        return user;
    }

    @Override
    public User find(UUID userId) {

        return jcfUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자 조회 실패: id=" + userId));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(jcfUserRepository.findAll());
    }


    @Override
    public User update(UUID userId, String userName, String email, String password) {
        User user = find(userId);
        user.update(userName, email, password);
        return user;
    }

    @Override
    public void delete(UUID userId) {

        find(userId);
        jcfUserRepository.deleteById(userId);
    }
}
