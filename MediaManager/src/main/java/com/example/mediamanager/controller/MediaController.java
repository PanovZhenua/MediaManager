// controller/MediaController.java
package com.example.mediamanager.controller;

import com.example.mediamanager.model.*;
import com.example.mediamanager.util.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.File;
import java.io.IOException;

public class MediaController {
    private static final ObservableList<ImageRecord> images = FXCollections.observableArrayList();
    private static final ObservableList<ExcelData> excelFiles = FXCollections.observableArrayList();

    public static ObservableList<ImageRecord> getImages() { return images; }
    public static ObservableList<ExcelData> getExcelFiles() { return excelFiles; }

    public static void addImage(File file, String customName) throws IOException {
        if (!ImageUtil.isValidImageFormat(file.getName())) {
            throw new IOException("Неподдерживаемый формат изображения");
        }
        ImageRecord record = ImageUtil.saveImage(file, customName);
        images.add(record);
    }

    public static void addExcelFile(File file) throws IOException {
        ExcelData data = ExcelUtil.readExcelFile(file);
        excelFiles.add(data);
    }

    public static void removeImage(ImageRecord record) {
        images.remove(record);
    }

    public static void removeExcelFile(ExcelData data) {
        excelFiles.remove(data);
    }
}
