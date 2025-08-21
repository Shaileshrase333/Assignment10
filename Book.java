package Assignment10;

public class Book implements Comparable<Book> {
    int bookid;
    String title;
    double price;

    public Book(int bookid, String title, double price) {
        this.bookid = bookid;
        this.title = title;
        this.price = price;
    }

    public int compareTo(Book other) {
        if (this.price > other.price) {
            return 1;
        } else if (this.price < other.price) {
            return -1;
        } else {
            return this.title.compareTo(other.title);
        }
    }

    public String toString() {
        return bookid + " - " + title + " - " + price;
    }
}
