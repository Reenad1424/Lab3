package org.example;

import java.util.ArrayList;
public class Main {

        public static void main(String[] args) {
            //Create inventory and data of the stor
            ArrayList<Media> storeInventory = new ArrayList<>();
            ArrayList<User> usersList = new ArrayList<>();
            Store myStore = new Store(storeInventory, usersList);

            //Create items (Books, Movies, Music)
            Novel novel = new Novel("Great Gatsby", "Fitzgerald", "N101", 25.0, 5, "Classic");
            AcademicBook academic = new AcademicBook("Java basics", "Dr. Sami", "A202", 60.0, 3, "Programming");
            Music music = new Music("Imagine", "John Lennon", "M303", 9.99, "John Lennon");
            Movie movie = new Movie("Inception", "Nolan", "V404", 15.0, 148);

            myStore.addMedia(novel);
            myStore.addMedia(academic);
            myStore.addMedia(music);
            myStore.addMedia(movie);

            // Add users
            User user1 = new User("Ahmed", "ahmed@email.com");
            User user2 = new User("Sara", "sara@email.com");
            myStore.addUser(user1);
            myStore.addUser(user2);

            System.out.println("--- 1. Display All Media ---");
            ArrayList<Media> allMedia = myStore.getMedias();
            for (int i = 0; i < allMedia.size(); i++) {
                System.out.println((i + 1) + ". " + allMedia.get(i).toString());
            }

            System.out.println("\n--- 2. Shopping & Cart Management ---");
            user1.addToCart(novel);
            user1.addToCart(music);
            user1.addToCart(movie);

            System.out.println("Cart before removal:");
            for (int i = 0; i < user1.getShoppingCart().size(); i++) {
                System.out.println("- " + user1.getShoppingCart().get(i).getTitle());
            }

            user1.removeFromCart(music); // delete music from the cart
            System.out.println("Cart after removing Imagine:");
            for (int i = 0; i < user1.getShoppingCart().size(); i++) {
                System.out.println("- " + user1.getShoppingCart().get(i).getTitle());
            }

            user1.checkout();
            System.out.println("\nPurchased Items (Ahmed):");
            for (int i = 0; i < user1.getPurchasedMedia().size(); i++) {
                System.out.println("- " + user1.getPurchasedMedia().get(i).getTitle());
            }

            System.out.println("\n--- 3. Updated Price for Imagine: ---");
            music.setPrice(12.99);
            System.out.println("The price of Imagine after updated: " + music.getPrice());

            music.listen(user2);
            movie.watch(user2);
            System.out.println("Sara's Direct Purchases: " + user2.getPurchasedMedia().size());

            System.out.println("\n--- 4. Recommendations & Playlists ---");
            ArrayList<Movie> movieCatalog = new ArrayList<>();
            movieCatalog.add(movie);
            movieCatalog.add(new Movie("Interstellar", "Nolan", "V505", 18.0, 169));
            movie.recommendSimilarMovies(movieCatalog);

            ArrayList<Music> musicCatalog = new ArrayList<>();
            musicCatalog.add(music);
            musicCatalog.add(new Music("Give Peace a Chance", "John Lennon", "M404", 12.0, "John Lennon"));
            music.generatePlaylist(musicCatalog);

            System.out.println("\n--- 5. Reviews & Ratting ---");
            novel.addReview(new Review("Ahmed", 5.0, "Amazing!"));
            novel.addReview(new Review("Sara", 4.8, "Excellent."));
            System.out.println("Gatsby Avg Rating: " + novel.getAverageRating());
            System.out.println("Is Gatsby Bestseller? " + novel.isBestseller());
            System.out.println("Gatsby Media Type: " + novel.getMediaType());

            System.out.println("\n--- 6. Store Search & Stock Management ---");
            myStore.searchBook(" Great Gatsby");

            System.out.println("The stock after perches "+novel.getTitle()+": "+ novel.getStock());
            novel.restock(5);
            System.out.println(novel.getTitle()+" Stock after restock: " + novel.getStock());

            System.out.println("\n--- 7. Registered Users List ---");
            myStore.displayUsers();
        }
    }










