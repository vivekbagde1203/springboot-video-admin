package com.example.videoapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class LocalStorageService implements StorageService {

    @Value("${storage.local.base-dir:./videos}")
    private String baseDir;

    @Override
    public String save(String name, InputStream data, String contentType, long size) throws Exception {
        Path dir = Path.of(baseDir);
        Files.createDirectories(dir);
        String key = UUID.randomUUID().toString() + "-" + name;
        Path out = dir.resolve(key);
        try (OutputStream os = Files.newOutputStream(out)) {
            data.transferTo(os);
        }
        return key;
    }

    @Override
    public InputStream get(String storageKey) throws Exception {
        Path file = Path.of(baseDir).resolve(storageKey);
        return Files.newInputStream(file);
    }
}
