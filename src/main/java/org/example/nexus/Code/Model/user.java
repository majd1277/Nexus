package org.example.nexus.Code.Model;

public class user {

    private  long PhoneNumber;
    private  String Name;
    private String username;
    private String passWord;
    private String gmail;
    private Task tasks;
    private calendar calendar;
    private int age;

    public user(long phoneNumber, String name, String username, String passWord, String gmail, Task tasks, calendar calendar, int age) {
        PhoneNumber = phoneNumber;
        Name = name;
        this.username = username;
        this.passWord = passWord;
        this.gmail = gmail;
        this.tasks = tasks;
        this.calendar = calendar;
        this.age = age;
    }

    public long getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public Task getTasks() {
        return tasks;
    }

    public void setTasks(Task tasks) {
        this.tasks = tasks;
    }

    public calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(calendar calendar) {
        this.calendar = calendar;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 12) {
            System.out.println("under 12 years old cant use this app");
        }
       else{ this.age = age;}
    }
}

