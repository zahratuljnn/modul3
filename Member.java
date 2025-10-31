class Member {
    private String name;
    private String memberId;
    private int borrowedBooksCount;

    public Member(String name, String memberId, int borrowedBooksCount) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooksCount = borrowedBooksCount;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public int getBorrowedBooksCount() { return borrowedBooksCount; }
    public void setBorrowedBooksCount(int count) {
        this.borrowedBooksCount = count;
    }

    public void displayMemberInfo() {
        System.out.println("Name: " + name);
        System.out.println("Member ID: " + memberId);
        System.out.println("Books Borrowed: " + borrowedBooksCount);
    }
}