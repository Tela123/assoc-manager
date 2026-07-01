package com.assoc.models;

public class Report {

    private int id;
    private int meetingId;
    private String contenu;
    private String resume;
    private String dateCreation;

    public Report() {
    }

    public Report(int id, int meetingId,
                  String contenu, String resume,
                  String dateCreation) {
        this.id = id;
        this.meetingId = meetingId;
        this.contenu = contenu;
        this.resume = resume;
        this.dateCreation = dateCreation;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMeetingId() { return meetingId; }
    public void setMeetingId(int meetingId) { this.meetingId = meetingId; }

    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }

    public String getResume() { return resume; }
    public void setResume(String resume) { this.resume = resume; }

    public String getDateCreation() { return dateCreation; }
    public void setDateCreation(String dateCreation) { this.dateCreation = dateCreation; }
}