// Main.java
package com.example.mediamanager;

import com.example.mediamanager.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();

        Tab imageUploadTab = new Tab("Загрузка изображений");
        imageUploadTab.setContent(new ImageUploadView());

        Tab imageGalleryTab = new Tab("Галерея изображений");
        imageGalleryTab.setContent(new ImageGalleryView());

        Tab excelUploadTab = new Tab("Загрузка Excel");
        excelUploadTab.setContent(new ExcelUploadView());

        Tab excelViewTab = new Tab("Просмотр Excel");
        excelViewTab.setContent(new ExcelTableView());

        tabPane.getTabs().addAll(imageUploadTab, imageGalleryTab, excelUploadTab, excelViewTab);

        Scene scene = new Scene(tabPane, 800, 600);
        primaryStage.setTitle("Media Manager");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
