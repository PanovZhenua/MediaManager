// view/ImageGalleryView.java
package com.example.mediamanager.view;

import com.example.mediamanager.controller.MediaController;
import com.example.mediamanager.model.ImageRecord;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import java.io.File;

public class ImageGalleryView extends VBox {
    private TableView<ImageRecord> tableView = new TableView<>();

    public ImageGalleryView() {
        TableColumn<ImageRecord, String> nameCol = new TableColumn<>("Имя");
        nameCol.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getName()));

        TableColumn<ImageRecord, String> formatCol = new TableColumn<>("Формат");
        formatCol.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getFormat()));

        TableColumn<ImageRecord, String> sizeCol = new TableColumn<>("Размер (байт)");
        sizeCol.setCellValueFactory(cd -> new SimpleStringProperty(String.valueOf(cd.getValue().getSize())));

        tableView.getColumns().addAll(nameCol, formatCol, sizeCol);
        tableView.setItems(MediaController.getImages());

        Button viewButton = new Button("Просмотр");
        Button deleteButton = new Button("Удалить");
        deleteButton.setDisable(true);

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            deleteButton.setDisable(n == null);
            viewButton.setDisable(n == null);
        });

        viewButton.setOnAction(e -> {
            ImageRecord selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) showImageWindow(selected);
        });

        deleteButton.setOnAction(e -> {
            ImageRecord selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) MediaController.removeImage(selected);
        });

        HBox buttons = new HBox(10, viewButton, deleteButton);
        setSpacing(10);
        setPadding(new Insets(10));
        getChildren().addAll(tableView, buttons);
    }

    private void showImageWindow(ImageRecord record) {
        try {
            Image image = new Image(new File(record.getPath()).toURI().toString());
            ImageView imageView = new ImageView(image);
            imageView.setPreserveRatio(true);
            imageView.setFitWidth(600);

            Stage stage = new Stage();
            stage.setTitle(record.getName());
            stage.setScene(new Scene(new VBox(imageView), 650, 500));
            stage.show();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Не удалось открыть изображение: " + e.getMessage());
            alert.showAndWait();
        }
    }
}