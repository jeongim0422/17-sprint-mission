package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.dto.BinaryContentCreateRequest;
import com.sprint.mission.discodeit.dto.UserCreateRequest;
import com.sprint.mission.discodeit.dto.UserDto;
import com.sprint.mission.discodeit.dto.UserUpdateRequest;
import com.sprint.mission.discodeit.entity.BinaryContent;
import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.entity.UserStatus;
import com.sprint.mission.discodeit.repository.BinaryContentRepository;
import com.sprint.mission.discodeit.repository.UserRepository;
import com.sprint.mission.discodeit.repository.UserStatusRepository;
import com.sprint.mission.discodeit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BasicUserService implements UserService {

    private final UserRepository userRepository;
    private final UserStatusRepository userStatusRepository;
    private final BinaryContentRepository binaryContentRepository;

    @Override
    public UserDto create(UserCreateRequest request,
                          Optional<BinaryContentCreateRequest> profile) {
        // 저장 전 이름과 이메일 중복 확인
        if (userRepository.existsByUserName(request.userName())){
            throw new IllegalArgumentException("이미 있는 username입니다: " + request.userName());
        }
        if (userRepository.existsByUserName(request.email())){
            throw new IllegalArgumentException("이미 있는 email입니다: " + request.email());
        }
        // 프로필 이미지가 있다면 BinaryContent 로 저장 후 id 를 받음
        UUID profileId = null;
        if (profile.isPresent()){
            BinaryContentCreateRequest p = profile.get();
            profileId = binaryContentRepository.save(
                    new BinaryContent(p.fileName(), p.contentType(), p.bytes())).getId();
        }
        User user = userRepository.save(new User(request.userName(), request.email(),
                request.password(), profileId));
        userStatusRepository.save(new UserStatus(user.getId(), Instant.now()));
        return toDto(user);
    }

    @Override
    public UserDto find(UUID userId) {
        return toDto(findUser(userId));
    }

    @Override
    public List<UserDto> findAll() {
        return userRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public UserDto update(UUID userId, UserUpdateRequest request,
                          Optional<BinaryContentCreateRequest> profile) {

        throw new UnsupportedOperationException("아직 만들지 않았습니다.");
    }

    @Override
    public void delete(UUID userId) {
        User user = userRepository.deleteById(userId);
        throw new UnsupportedOperationException("아직 만들지 않았습니다.");
    }

    private User findUser(UUID userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("사용자를 찾을 수 없습니다. id=" + userId));
    }

    private UserDto toDto(User user){
        boolean isOnline = userStatusRepository.findByUserId(user.getId())
                .map(UserStatus::isOnline)
                .orElse(false);
        return new UserDto(user.getId(), user.getCreatedAt(), user.getUpdatedAt(),
                user.getUserName(), user.getEmail(), user.getProfileId(), isOnline);
    }
}
