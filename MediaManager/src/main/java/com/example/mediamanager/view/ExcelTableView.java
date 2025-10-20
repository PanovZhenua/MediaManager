// view/ExcelTableView.java
package com.example.mediamanager.view;

import com.example.mediamanager.controller.MediaController;
import com.example.mediamanager.model.ExcelData;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import java.util.List;

public class ExcelTableView extends VBox {
    private ListView<ExcelData> listView = new ListView<>();

    public ExcelTableView() {
        listView.setCellFactory(lv -> new ListCell<ExcelData>() {
            @Override
            protected void updateItem(ExcelData item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item.getFileName());
            }
        });

        listView.setItems(MediaController.getExcelFiles());

        Button viewButton = new Button("Просмотр данных");
        Button deleteButton = new Button("Удалить");
        deleteButton.setDisable(true);

        listView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            deleteButton.setDisable(n == null);
            viewButton.setDisable(n == null);
        });

        viewButton.setOnAction(e -> {
            ExcelData selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) showExcelDataWindow(selected);
        });

        deleteButton.setOnAction(e -> {
            ExcelData selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) MediaController.removeExcelFile(selected);
        });

        HBox buttons = new HBox(10, viewButton, deleteButton);
        setSpacing(10);
        setPadding(new Insets(10));
        getChildren().addAll(new Label("Загруженные Excel файлы:"), listView, buttons);
    }

    private void showExcelDataWindow(ExcelData data) {
        TableView<List<String>> tableView = new TableView<>();

        // Создаем колонки динамически
        if (!data.getData().isEmpty()) {
            List<String> firstRow = data.getData().get(0);
            for (int i = 0; i < firstRow.size(); i++) {
                final int colIndex = i;
                TableColumn<List<String>, String> column = new TableColumn<>("Колонка " + (i + 1));
                column.setCellValueFactory(cellData -> {
                    List<String> row = cellData.getValue();
                    return new SimpleStringProperty(colIndex < row.size() ? row.get(colIndex) : "");
                });
                tableView.getColumns().add(column);
            }
        }

        tableView.getItems().addAll(data.getData());

        Stage stage = new Stage();
        stage.setTitle("Данные из: " + data.getFileName());
        stage.setScene(new Scene(new VBox(tableView), 800, 600));
        stage.show();
    }
}