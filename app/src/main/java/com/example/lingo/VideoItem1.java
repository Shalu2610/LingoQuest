package com.example.lingo;

public class VideoItem1 {
    private String title;
    private int videoResId;
    private int thumbnailResId;

    public VideoItem1(String title, int videoResId, int thumbnailResId) {
        this.title = title;
        this.videoResId = videoResId;
        this.thumbnailResId = thumbnailResId;
    }

    public String getTitle() {
        return title;
    }

    public int getVideoResId() {
        return videoResId;
    }

    public int getThumbnailResId() {
        return thumbnailResId;
    }
}