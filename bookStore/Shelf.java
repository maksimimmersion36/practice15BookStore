package bookStore;

public class Shelf {
    private Book[] shelf;

    public Book getBook(int index){
        if (shelf[index] != null) {
            Book tempClone = shelf[index];
            shelf[index] = null;
            return tempClone;
        }
        return null;
    }


    public void putBookInShelf(Book book){
        for (int i = 0; i < shelf.length; i++) {
            if(shelf[i] == null) {

                shelf[i] = book;
                System.out.println("Книгу покладено під індексом "+ i);
                return;
            }
        }
        System.out.println("Не знайшлося місця");
    }

    public Book[] getCloneShelf(){
        return shelf.clone();
    }

    public Shelf(int sizeShelf) {
        this.shelf = new Book[sizeShelf];
    }
}
