package com.example.gametracker.model;

public class Game {
    private int id;
    private String name;
    private String genre;
    private String platform;
    private double rating;
    private String status;

    public Game() {
    }

    public Game(int id, String name, String genre, String platform, double rating, String status) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.platform = platform;
        this.rating = rating;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "id=" + id +
                " name='" + name + '\'' +
                " genre='" + genre + '\'' +
                " platform='" + platform + '\'' +
                " rating=" + rating +
                " status='" + status + '\'';
    }
}
