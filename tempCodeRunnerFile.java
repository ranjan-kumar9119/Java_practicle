import java.util.Scanner;

class Book {
    int bookId;
    String title;
    String author;
    int pages;
}

public class experiments8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Number of books
        int N = sc.nextInt();

        Book maxBook = null;

        for (int i = 0; i < N; i++) {
            Book b = new Book();

            // Reading book details
            b.bookId = sc.nextInt();
            b.title = sc.next();
            b.author = sc.next();
            b.pages = sc.nextInt();

            // Find book with maximum pages
            if (maxBook == null || b.pages > maxBook.pages) {
                maxBook = b;
            }
        }

        // Print title of the book with maximum pages
        System.out.println(maxBook.title);

        sc.close();
    }
}
