package com.example.videoapp.repository;

import com.example.videoapp.model.VideoMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<VideoMetadata, Long> {}
