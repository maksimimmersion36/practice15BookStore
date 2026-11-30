package bookStore;

public class Book {
    private final String name;
    private int price;
    private final String author;

    @Override // просто щоб зручніше було виводити дані
    public String toString(){
        return """
                Книга %s
                Автор %s
                Ціна %d
                """.formatted(this.name, this.author, this.price);
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public Book(String author, int price, String name) {
        this.author = author;
        this.price = price;
        this.name = name;
    }
}
