class Book extends LibraryItem implements Borrowable {
    private String title;
    private String author;
    private int stock;
    private double price;


    private static final double DISCOUNT_RATE = 0.15;

    /**
     *
     * @param title     nama buku
     * @param author    nama penulis buku yang sudah tertulis
     * @param stock     stock buku yang tersedia di perpustakaan
     * @param price     harga yang sudah tercantum
     */
    public Book(String title, String author, int stock, double price) {
        super(title, author, price);
        this.title = title;
        this.author = author;
        this.stock = stock;
        this.price = price;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    private double calculateDiscount() {
        return price * DISCOUNT_RATE;
    }
    private double calculateFinalPrice() {
        return price - calculateDiscount();
    }

    @Override
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Stock: " + stock);
        System.out.println("Price: Rp " + price);
        System.out.println("Discount: Rp " + calculateDiscount());
        System.out.println("Final Price: Rp " + calculateFinalPrice());
    }

    @Override
    public void borrowItem() {
        if (stock > 0) {
            stock--;
            System.out.println("Book borrowed successfully");
        } else {
            System.out.println("Out of stock");
        }
    }

    @Override
    public void returnItem() {
        stock++;
        System.out.println("Book returned successfully");
    }

    @Override
    public boolean isAvailable() {
        return stock > 0;
    }
}
