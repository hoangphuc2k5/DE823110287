package bai7.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bai7.Controller.*;
import bai7.entity.*;
import bai7.service.CategoryService;
import bai7.service.UserService;

import bai7.repository.*;

public interface VideoService {
    
    List<Video> findAll();
    
    Optional<Video> findById(String videoId);
    
    Video save(Video video);
    
    void deleteById(String videoId);
    
    List<Video> findByTitleContaining(String title);
    
    List<Video> findByDescriptionContaining(String description);
    
    Page<Video> findAll(Pageable pageable);
    
    Page<Video> findByTitleContaining(String title, Pageable pageable);
    
    Page<Video> findByDescriptionContaining(String description, Pageable pageable);
    
    List<Video> findByCategoryId(Integer categoryId);
    
    Page<Video> findByCategoryId(Integer categoryId, Pageable pageable);
    
    List<Video> findActiveVideos();
    
    Page<Video> findActiveVideos(Pageable pageable);
}