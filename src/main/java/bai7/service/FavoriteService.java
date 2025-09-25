package bai7.service;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import bai7.entity.Favorite;

public interface FavoriteService {
    List<Favorite> findAll();
    Optional<Favorite> findById(Integer favoriteId);
    Favorite save(Favorite favorite);
    void deleteById(Integer favoriteId);
    Page<Favorite> findAll(Pageable pageable);
}
