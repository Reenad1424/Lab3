package org.example;

import java.util.ArrayList;


class Store {
    private ArrayList<Media> medias = new ArrayList<Media>();
    private ArrayList<User> users = new ArrayList<User>();

    public Store(){}
    public Store(ArrayList<Media> medias) {
        this.medias = medias;
    }

    public Store(ArrayList<Media> medias, ArrayList<User> users) {
        this.medias = medias;
        this.users = users;
    }

    public ArrayList<Media> getMedias() {
        return medias; }
    public void setMedias(ArrayList<Media> medias) {
        this.medias = medias; }

    public ArrayList<User> getUsers() {
        return users; }
    public void setUsers(ArrayList<User> users) {
        this.users = users; }

    public void addUser(User user) {
        users.add(user);
    }

    public void displayUsers() {
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i).getUsername());
        }
    }

    public void addMedia(Media media) {
        medias.add(media);
    }

    public void displayMedias() {
        System.out.println("--- Available Media ---");
        for (int i = 0; i < medias.size(); i++) {
            System.out.println(medias.get(i).toString());
        }
    }

    public Book searchBook(String title) {
        for (int i = 0; i < medias.size(); i++) {
            Media m = medias.get(i);


            if (m.getMediaType().contains("Book")) {

                if (m.getTitle().equalsIgnoreCase(title)) {
                    System.out.println("Book Found: " + m.toString());
                    return (Book) m;
                }
            }
        }
        return null;
    }


    @Override
    public String toString() {
        return "Store: [Medias Count: " + medias.size() + ", Users Count: " + users.size() + "]";
    }
}



