package com.example.mediamanager.model;// model/ImageRecord.java

public class ImageRecord {
    private String name;
    private String path;
    private String format;
    private long size;

    public ImageRecord(String name, String path, String format, long size) {
        this.name = name;
        this.path = path;
        this.format = format;
        this.size = size;
    }

    // Геттеры и сеттеры
    public String getName() { return name; }
    public String getPath() { return path; }
    public String getFormat() { return format; }
    public long getSize() { return size; }
    public void setName(String name) { this.name = name; }
}
