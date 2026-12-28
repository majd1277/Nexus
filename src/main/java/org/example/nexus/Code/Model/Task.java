package org.example.nexus.Code.Model;

import java.time.LocalDate;

public class Task {
    private LocalDate date;
    private String title;
    private boolean IsItToDay;
    private String bio;
    private boolean IsItDone;

    // AI and XP
    private int aiScore;
    private boolean isXPRewarded;

    public Task(LocalDate date, String title, boolean isItToDay,
                String bio, boolean isItDone) {
        this.date = date;
        this.title = title;
        IsItToDay = isItToDay;
        this.bio = bio;
        IsItDone = isItDone;

        this.aiScore = 0;
        this.isXPRewarded = false;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isItToDay() {
        return IsItToDay;
    }

    public void setItToDay(boolean itToDay) {
        IsItToDay = itToDay;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public boolean isItDone() {
        return IsItDone;
    }

    public void setItDone(boolean itDone) {
        IsItDone = itDone;
    }

    public int getAiScore() {
        return aiScore;
    }

    public void setAiScore(int aiScore) {
        if (aiScore >= 1 && aiScore <= 10) {
            this.aiScore = aiScore;
        }
    }

    public boolean isXPRewarded() {
        return isXPRewarded;
    }

    public void setXPRewarded(boolean XPRewarded) {
        isXPRewarded = XPRewarded;
    }
}