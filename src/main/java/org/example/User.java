package org.example;

import java.util.ArrayList;

class User {
    private String username;
    private String email;
    private ArrayList<Media> purchasedMedia = new ArrayList<Media>();
    private ArrayList<Media> shoppingCart = new ArrayList<Media>();

    public User() {}
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username; }
    public void setUsername(String username) {
        this.username = username; }

    public String getEmail() {
        return email; }
    public void setEmail(String email) {
        this.email = email; }

    public ArrayList<Media> getPurchasedMedia() {
        return purchasedMedia; }
    public void setPurchasedMedia(ArrayList<Media> purchasedMedia) {
        this.purchasedMedia = purchasedMedia; }

    public ArrayList<Media> getShoppingCart() {
        return shoppingCart; }
    public void setShoppingCart(ArrayList<Media> shoppingCart) {
        this.shoppingCart = shoppingCart; }

    public void addToCart(Media media) {
        shoppingCart.add(media);
    }

    public void removeFromCart(Media media) {
        shoppingCart.remove(media);
    }

    public void checkout() {
        for (int i = shoppingCart.size() - 1; i >= 0; i--) {
            Media item = shoppingCart.get(i);

            if (item.getMediaType().contains("Book") || item.getMediaType().contains("Novel")) {
                Book b = (Book) item;
                b.purchase(this);
            } else {
                purchasedMedia.add(item);
            }

            shoppingCart.remove(i);
        }
    }


    @Override
    public String toString() {
        return "User: " + username + " | Email: " + email + " | Items Purchased: " + purchasedMedia.size();
    }
}
