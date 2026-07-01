package com.assoc.models;

public class Document {

    private int id;
    private int meetingId;
    private String titre;
    private String type;
    private String filePath;
    private String dateCreation;

    public Document() {
    }

    public Document(int id, int meetingId, String titre,
                    String type, String filePath, String dateCreation) {
        this.id = id;
        this.meetingId = meetingId;
        this.titre = titre;
        this.type = type;
        this.filePath = filePath;
        this.dateCreation = dateCreation;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMeetingId() { return meetingId; }
    public void setMeetingId(int meetingId) { this.meetingId = meetingId; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getDateCreation() { return dateCreation; }
    public void setDateCreation(String dateCreation) { this.dateCreation = dateCreation; }
}