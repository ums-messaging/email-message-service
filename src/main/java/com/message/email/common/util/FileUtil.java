package com.message.email.common.util;

import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class FileUtil {

    public static Path createTempFile(String prefix, String suffix) {
        try {
            return Files.createTempFile(prefix + "-", suffix);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String generateFilePaths(String... paths) {
        StringBuffer buffer = new StringBuffer();
        try {
            for (String path : paths) {
                if(StringUtils.hasText(path)) {
                    buffer.append(path);
                    buffer.append("/");
                }
            }
            return buffer.toString().substring(0, buffer.length()-1);
        } catch (Exception e) {
//            throw FilePathGeneratedException.of(FileErrorCode.FILE_GENERATED_FAIL, e);
            throw new RuntimeException(e);
        }
    }

    public static void deleteFile(Path tempFile) {
        try {
            Files.deleteIfExists(tempFile);
        } catch (IOException e) {
        }
    }
}
