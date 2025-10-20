// util/ImageUtil.java
package com.example.mediamanager.util;

import com.example.mediamanager.model.ImageRecord;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ImageUtil {
    private static final String IMAGES_DIR = "images/";

    static {
        try {
            Files.createDirectories(Paths.get(IMAGES_DIR));
        } catch (IOException e) {}
    }

    public static ImageRecord saveImage(File sourceFile, String customName) throws IOException {
        String extension = getFileExtension(sourceFile.getName());
        String fileName = (customName != null && !customName.trim().isEmpty()) ?
                customName + "." + extension : sourceFile.getName();

        Path targetPath = Paths.get(IMAGES_DIR + fileName);
        Files.copy(sourceFile.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);

        return new ImageRecord(fileName, targetPath.toString(), extension, sourceFile.length());
    }

    private static String getFileExtension(String fileName) {
        int index = fileName.lastIndexOf('.');
        return index > 0 ? fileName.substring(index + 1).toLowerCase() : "";
    }

    public static boolean isValidImageFormat(String fileName) {
        String ext = getFileExtension(fileName);
        return Arrays.asList("jpg", "jpeg", "png", "gif", "bmp", "webp").contains(ext);
    }
}