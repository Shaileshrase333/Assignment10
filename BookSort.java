package Assignment10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookSort {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Java Basics", 400.0));
        books.add(new Book(2, "Data Structures", 350.0));
        books.add(new Book(3, "Algorithms", 350.0));
        books.add(new Book(4, "Operating Systems", 500.0));

        Collections.sort(books);

        for (Book b : books) {
            System.out.println(b);
        }
    }
}
