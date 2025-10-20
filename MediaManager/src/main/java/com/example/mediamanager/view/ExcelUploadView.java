// view/ExcelUploadView.java
package com.example.mediamanager.view;

import com.example.mediamanager.controller.MediaController;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import java.io.File;

public class ExcelUploadView extends VBox {
    public ExcelUploadView() {
        Button selectButton = new Button("Загрузить Excel файл");
        Label statusLabel = new Label("Готов к загрузке Excel");

        selectButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Выберите Excel файл");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Excel файлы", "*.xlsx", "*.xls")
            );

            File file = fileChooser.showOpenDialog(getScene().getWindow());
            if (file != null) {
                try {
                    MediaController.addExcelFile(file);
                    statusLabel.setText("Excel файл успешно загружен: " + file.getName());
                } catch (Exception ex) {
                    statusLabel.setText("Ошибка: " + ex.getMessage());
                }
            }
        });

        setSpacing(10);
        setPadding(new Insets(10));
        getChildren().addAll(selectButton, statusLabel);
    }
}