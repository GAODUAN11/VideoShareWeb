package org.example.videoshareweb01.model;

import java.time.Instant;

public class Video {
    private String id;
    private String owner; // username
    private String title;
    private String description;
    private boolean isPublic;
    private String filename; // stored filename
    private Instant uploadedAt;

    public Video(String id, String owner, String title, String description, boolean isPublic, String filename, Instant uploadedAt) {
        this.id = id;
        this.owner = owner;
        this.title = title;
        this.description = description;
        this.isPublic = isPublic;
        this.filename = filename;
        this.uploadedAt = uploadedAt;
    }

    public String getId() { return id; }
    public String getOwner() { return owner; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isPublic() { return isPublic; }
    public String getFilename() { return filename; }
    public Instant getUploadedAt() { return uploadedAt; }
}
