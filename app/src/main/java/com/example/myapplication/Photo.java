package com.example.myapplication;

public class Photo {
    private String filename;
    private int category;
    private int downloads;

    public Photo(String filename, int category, int downloads) {
        this.filename = filename;
        this.category = category;
        this.downloads = downloads;
    }

    public void download(){
        this.downloads++;
    }

    public String getFilename() {
        return filename;
    }
    public int getCategory() {
        return category;
    }
    public int getDownloads() {
        return downloads;
    }
}
