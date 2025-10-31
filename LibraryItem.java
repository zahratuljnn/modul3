abstract class LibraryItem {
    protected String title;
    protected String author;
    protected double price;

    public LibraryItem(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method abstract yang harus diimplementasi subclass
    public abstract void displayInfo();
}

interface Borrowable {
    void borrowItem();
    void returnItem();
    boolean isAvailable();
}