package com.example.techjourney.model;

import java.time.LocalDate;

public class StudyRecord {
    private LocalDate studyDate;
    private String subject;
    private int studyMinutes;
    private String memo;

    public LocalDate getStudyDate() {
        return studyDate;
    }
    public void setStudyDate(LocalDate studyDate) {
        this.studyDate = studyDate;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public int getStudyMinutes() {
        return studyMinutes;
    }
    public void setStudyMinutes(int studyMinutes) {
        this.studyMinutes = studyMinutes;
    }
    public String getMemo() {
        return memo;
    }
    public void setMemo(String memo) {
        this.memo = memo;
    }
}
