// model/ExcelData.java
package com.example.mediamanager.model;

import java.util.List;

public class ExcelData {
    private String fileName;
    private List<List<String>> data;

    public ExcelData(String fileName, List<List<String>> data) {
        this.fileName = fileName;
        this.data = data;
    }

    public String getFileName() { return fileName; }
    public List<List<String>> getData() { return data; }
}