class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Programming",
                "John Doe", 5, 100000);
        Member member = new Member("Alice", "M001", 2);

        book.displayInfo();
        System.out.println();
        member.displayMemberInfo();
        System.out.println();
        book.borrowItem();

        // Test method baru dari interface
        if (book.isAvailable()) {
            System.out.println("Book is available");
        }
    }
}