package org.example.model;

public class Driver {
    private String id, username, pwd, name, email;
    private double rating;
    private int ratingCount;

    public Driver(String id, String username, String pwd, String name, String email, double rating) {
        this.id = id;
        this.username = username;
        this.pwd = pwd;
        this.name = name;
        this.email = email;
        this.rating = rating;
        this.ratingCount = 1;
    }

    public static Driver fromLine(String line) {
        String[] parts = line.split("\\|");
        double rating = parts.length > 5 ? Double.parseDouble(parts[5]) : 0;
        Driver driver = new Driver(parts[0], parts[1], parts[2], parts[3], parts[4], rating);
        if (parts.length > 6) {
            driver.setRatingCount(Integer.parseInt(parts[6]));
        }
        return driver;
    }

    public String toLine() {
        return String.join("|", id, username, pwd, name, email,
                String.valueOf(rating), String.valueOf(ratingCount));
    }

    // Getters and setters
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPwd() { return pwd; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public double getRating() { return rating; }
    public int getRatingCount() { return ratingCount; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setRating(double rating) { this.rating = rating; }
    public void setRatingCount(int ratingCount) { this.ratingCount = ratingCount; }
}