package org.example;
import java.util.ArrayList;

class Music extends Media {
    private String artist;

    public Music(){}
    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }
    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void listen(User user) {
        user.getPurchasedMedia().add(this);
    }

    public void generatePlaylist(ArrayList<Music> musicCatalog) {
        System.out.println("Playlist based on artist " + artist + ":");
        for (int i = 0; i < musicCatalog.size(); i++) {
            Music m = musicCatalog.get(i);
            if (m.getAuteur().equals(this.getAuteur()) && !m.getTitle().equals(this.getTitle())) {
                System.out.println("- " + m.getTitle());
            }
        }
    }

    @Override
    public String getMediaType() {
        if (getPrice() >= 10) {
            return "Premium Music";
        } else {
            return "Music";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Artist: " + artist + ", Type: " + getMediaType();
    }
}


