
package org.example.nexus.Code;

import java.time.LocalDate;

public class user {

    private long PhoneNumber;
    private String Name;
    private String username;
    private String passWord;
    private String gmail;
    private Task tasks;
    private calendar calendar;
    private int age;

    // XP System
    private int totalXP = 0;
    private int level = 1;

    // Streak System
    private int streak = 0;
    private LocalDate lastCompletionDate;

    public user(long phoneNumber, String name, String username,
                String passWord, String gmail, Task tasks,
                calendar calendar, int age) {

        PhoneNumber = phoneNumber;
        Name = name;
        this.username = username;
        this.passWord = passWord;
        this.gmail = gmail;
        this.tasks = tasks;
        this.calendar = calendar;
        this.age = age;
    }

    // Phone Number
    public long getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    // Name
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    // Username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Password
    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    // Gmail
    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    // Tasks
    public Task getTasks() {
        return tasks;
    }

    public void setTasks(Task tasks) {
        this.tasks = tasks;
    }

    // Calendar
    public calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(calendar calendar) {
        this.calendar = calendar;
    }

    // Age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 12) {
            System.out.println("Under 12 years old can't use this app");
        } else {
            this.age = age;
        }
    }

    // XP Getters and Setters
    public int getTotalXP() {
        return totalXP;
    }

    public void setTotalXP(int totalXP) {
        this.totalXP = totalXP;
    }

    // Level Getters and Setters
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    // Streak Getters and Setters
    public int getStreak() {
        return streak;
    }

    public void setStreak(int streak) {
        this.streak = streak;
    }

    // Last Completion Date
    public LocalDate getLastCompletionDate() {
        return lastCompletionDate;
    }

    public void setLastCompletionDate(LocalDate lastCompletionDate) {
        this.lastCompletionDate = lastCompletionDate;
    }
}
