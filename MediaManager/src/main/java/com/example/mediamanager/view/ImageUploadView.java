// view/ImageUploadView.java
package com.example.mediamanager.view;

import com.example.mediamanager.controller.MediaController;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import java.io.File;

public class ImageUploadView extends VBox {
    public ImageUploadView() {
        TextField nameField = new TextField();
        nameField.setPromptText("Введите имя для изображения (опционально)");

        Button selectButton = new Button("Выбрать изображение");
        Label statusLabel = new Label("Готов к загрузке");

        selectButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Выберите изображение");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Изображения", "*.jpg", "*.jpeg", "*.png", "*.gif", "*.bmp", "*.webp"),
                    new FileChooser.ExtensionFilter("Все файлы", "*.*")
            );

            File file = fileChooser.showOpenDialog(getScene().getWindow());
            if (file != null) {
                try {
                    MediaController.addImage(file, nameField.getText());
                    statusLabel.setText("Изображение успешно загружено: " + file.getName());
                    nameField.clear();
                } catch (Exception ex) {
                    statusLabel.setText("Ошибка: " + ex.getMessage());
                }
            }
        });

        setSpacing(10);
        setPadding(new Insets(10));
        getChildren().addAll(nameField, selectButton, statusLabel);
    }
}