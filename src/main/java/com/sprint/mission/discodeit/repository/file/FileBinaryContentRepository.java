package com.sprint.mission.discodeit.repository.file;

import com.sprint.mission.discodeit.entity.BinaryContent;
import com.sprint.mission.discodeit.repository.BinaryContentRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class FileBinaryContentRepository implements BinaryContentRepository {
    @Override
    public BinaryContent save(BinaryContent binaryContentId) {
        return null;
    }

    @Override
    public Optional<BinaryContent> findById(UUID binaryContentId) {
        return Optional.empty();
    }

    @Override
    public List<BinaryContent> findAll() {
        return List.of();
    }

    @Override
    public boolean existsById(UUID binaryContentId) {
        return false;
    }

    @Override
    public BinaryContent deleteById(UUID binaryContentId) {
        return null;
    }
}
