package com.assoc.models;

public class Attendance {

    private int id;
    private int memberId;
    private int meetingId;
    private String statut;

    public Attendance() {
    }

    public Attendance(int id, int memberId,
                      int meetingId, String statut) {
        this.id = id;
        this.memberId = memberId;
        this.meetingId = meetingId;
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getMeetingId() {
        return meetingId;
    }

    public void setMeetingId(int meetingId) {
        this.meetingId = meetingId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}