package bookStore;

import java.util.Scanner;

public class Run {

    // можна було б зробити клас для створення/передачі книг, але в рамках задачі
    // цього достатньо
    public static void twoBooks(Shelf shelf,Scanner scan){
        for (int i = 0; i < 2; i++) {
            int tempPrice;
            String tempName, tempAuthor;

            System.out.println("Author");
            tempAuthor = scan.nextLine();
            System.out.println("Name");
            tempName = scan.nextLine();
            System.out.println("Price");
            tempPrice = scan.nextInt();
            scan.nextLine();

            shelf.putBookInShelf(new Book(tempAuthor, tempPrice, tempName));
        }
    }


    // Більшість перевірок всередині усіх класів
    // було упущено в зв'язку з ціллю задачі
    void main() {
        Shelf shelf = new Shelf(25);
        Scanner scanner = new Scanner(System.in);

        Run.twoBooks(shelf, scanner);

        Book book1 = shelf.getBook(0);
        System.out.println(book1.toString());



    }
}
