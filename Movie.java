public class Movie {
    private int ID;
    private String title;
    private String director;
    private String genre;
    private int duration;
    private double price;

    public Movie(int ID, String title, String director, String genre, int duration, double price) {
        this.ID = ID;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.duration = duration;
        this.price = price;
    }

    public void display() {
        System.out.println("ID: " + ID);
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Price: $" + price);
        System.out.println("------------------------------");
    }
}
