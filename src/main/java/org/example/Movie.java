package org.example;
import java.util.ArrayList;

class Movie extends Media {
    private int duration;

    public Movie(){}
    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.getPurchasedMedia().add(this);
    }

    public void recommendSimilarMovies(ArrayList<Movie> movieCatalog) {
        System.out.println("Recommended movies by " + getAuteur() + ":");
        for (int i = 0; i < movieCatalog.size(); i++) {
            Movie m = movieCatalog.get(i);
            if (m.getAuteur().equals(this.getAuteur()) && !m.getTitle().equals(this.getTitle())) {
                System.out.println("- " + m.getTitle());
            }
        }
    }

    @Override
    public String getMediaType() {
        if (this.duration >= 120) {
            return "Long Movie";
        } else {
            return "Movie";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Duration: " + duration + " mins, Type: " + getMediaType();
    }
}
