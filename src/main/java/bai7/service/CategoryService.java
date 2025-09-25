package bai7.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bai7.entity.*;

public interface CategoryService {
    List<Category> findAll();
    Optional<Category> findById(Integer categoryId);
    Optional<Category> findByIdWithVideos(Integer categoryId);
    Category save(Category category);
    void deleteById(Integer categoryId);
    List<Category> findByCategorynameContaining(String name);
    Page<Category> findAll(Pageable pageable);
    Page<Category> findByCategorynameContaining(String name, Pageable pageable);
}