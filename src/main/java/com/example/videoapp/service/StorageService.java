package com.example.videoapp.service;

import java.io.InputStream;

public interface StorageService {
    String save(String name, InputStream data, String contentType, long size) throws Exception;
    InputStream get(String storageKey) throws Exception;
}
