// File: MovieTes.java
public class MovieTes {
    public static void main(String[] args) {
        // Membuat beberapa objek Movie dengan harga
        Movie movie1 = new Movie(1, "Inception", "Christopher Nolan", "Sci-Fi", 148, 9.99);
        Movie movie2 = new Movie(2, "Avengers: Endgame", "Anthony & Joe Russo", "Action", 181, 12.50);
        Movie movie3 = new Movie(3, "The Lion King", "Jon Favreau", "Animation", 118, 8.75);

        // Menampilkan informasi film menggunakan method display()
        movie1.display();
        movie2.display();
        movie3.display();
    }
}