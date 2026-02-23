package org.example.model;

public class Admin {
    private String id, username, pwd, name, email;

    public Admin(String id, String username, String pwd, String name, String email) {
        this.id = id;
        this.username = username;
        this.pwd = pwd;
        this.name = name;
        this.email = email;
    }

    public static Admin fromLine(String line) {
        String[] parts = line.split("\\|");
        // Handle legacy format with 4 parts (id|username|pwd|name)
        String email = parts.length > 4 ? parts[4] : "";
        return new Admin(parts[0], parts[1], parts[2], parts[3], email);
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
    public void setUsername(String username) { this.username = username; }
    public void setEmail(String email) { this.email = email; }
}