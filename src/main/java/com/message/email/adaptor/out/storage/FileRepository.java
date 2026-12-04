package com.message.email.adaptor.out.storage;


import com.message.email.common.code.file.FileStorageType;

import java.io.InputStream;

public interface FileRepository {
    boolean supports(FileStorageType storageType);
    InputStream getFileContent(String key);
}
