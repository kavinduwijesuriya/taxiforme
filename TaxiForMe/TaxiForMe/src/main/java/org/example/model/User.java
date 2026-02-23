package org.example.model;

public class User {
    private String id, username, pwd, name, email;

    public User(String id, String username, String pwd, String name, String email) {
        this.id = id;
        this.username = username;
        this.pwd = pwd;
        this.name = name;
        this.email = email;
    }

    public static User fromLine(String line) {
        String[] parts = line.split("\\|");
        return new User(parts[0], parts[1], parts[2], parts[3], parts[4]);
    }

    public String toLine() {
        return id + "|" + username + "|" + pwd + "|" + name + "|" + email;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPwd() { return pwd; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
}