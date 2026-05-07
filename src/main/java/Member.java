public class Member {

    private String name;
    private int borrowedBooks;

    // ✅ Constructor
    public Member(String name) {

        this.name = name;
        this.borrowedBooks = 0;
    }

    // ✅ Getter for name
    public String getName() {
        return name;
    }

    // ✅ Getter for borrowed books count
    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    // ✅ Borrow book
    public void borrowBook() {

        if (borrowedBooks >= 3) {

            throw new IllegalStateException(
                    "Cannot borrow more than 3 books"
            );
        }

        borrowedBooks++;
    }

    // ✅ Return book
    public void returnBook() {

        if (borrowedBooks == 0) {

            throw new IllegalStateException(
                    "No books to return"
            );
        }

        borrowedBooks--;
    }
}