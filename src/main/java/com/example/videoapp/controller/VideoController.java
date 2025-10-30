package com.example.videoapp.controller;

import com.example.videoapp.model.VideoMetadata;
import com.example.videoapp.repository.VideoRepository;
import com.example.videoapp.service.StorageService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/videos")
public class VideoController {
    private final StorageService storage;
    private final VideoRepository videoRepo;

    public VideoController(StorageService storage, VideoRepository videoRepo){ this.storage = storage; this.videoRepo = videoRepo; }

    @PostMapping("/upload")
    @PreAuthorize("hasRole('ADMIN')")
    public VideoMetadata upload(@RequestParam String title, @RequestParam MultipartFile file) throws Exception {
        String key = storage.save(file.getOriginalFilename(), file.getInputStream(), file.getContentType(), file.getSize());
        VideoMetadata vm = new VideoMetadata();
        vm.setTitle(title);
        vm.setStorageKey(key);
        vm.setContentType(file.getContentType());
        vm.setSize(file.getSize());
        return videoRepo.save(vm);
    }

    @GetMapping
    public List<VideoMetadata> list(){ return videoRepo.findAll(); }

    @GetMapping("/{id}/stream")
    public ResponseEntity<byte[]> stream(@PathVariable Long id) throws Exception {
        VideoMetadata vm = videoRepo.findById(id).orElseThrow();
        try (InputStream in = storage.get(vm.getStorageKey())){
            byte[] bytes = in.readAllBytes();
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, vm.getContentType())
                    .body(bytes);
        }
    }
}
