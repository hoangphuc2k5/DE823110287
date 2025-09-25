package bai7.service;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import bai7.entity.Share;

public interface ShareService {
    List<Share> findAll();
    Optional<Share> findById(Integer shareId);
    Share save(Share share);
    void deleteById(Integer shareId);
    Page<Share> findAll(Pageable pageable);
}
