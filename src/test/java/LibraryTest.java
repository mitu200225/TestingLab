import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    public void testBorrowBook() {
        Book book = new Book("1984", "Orwell");

        book.borrow();

        assertTrue(book.isBorrowed());
    }

    @Test
    public void testBorrowAlreadyBorrowedBook() {
        Book book = new Book("1984", "Orwell");

        book.borrow();

        Exception exception = assertThrows(
                IllegalStateException.class,
                () -> book.borrow()
        );

        assertEquals("Book already borrowed", exception.getMessage());
    }

    @Test
    public void testReturnBook() {
        Book book = new Book("1984", "Orwell");

        book.borrow();
        book.returnBook();

        assertFalse(book.isBorrowed());
    }

    @Test
    public void testReturnNotBorrowedBook() {
        Book book = new Book("1984", "Orwell");

        Exception exception = assertThrows(
                IllegalStateException.class,
                () -> book.returnBook()
        );

        assertEquals("Book was not borrowed", exception.getMessage());
    }

    @Test
    public void testMemberBorrowLimit() {
        Member member = new Member("Alice");

        member.borrowBook();
        member.borrowBook();
        member.borrowBook();

        assertEquals(3, member.getBorrowedBooks());
    }

    @Test
    public void testExceedBorrowLimit() {
        Member member = new Member("Alice");

        member.borrowBook();
        member.borrowBook();
        member.borrowBook();

        Exception exception = assertThrows(
                IllegalStateException.class,
                () -> member.borrowBook()
        );

        assertEquals(
                "Cannot borrow more than 3 books",
                exception.getMessage()
        );
    }

    @Test
    public void testMemberReturnBook() {
        Member member = new Member("Alice");

        member.borrowBook();
        member.borrowBook();

        member.returnBook();

        assertEquals(1, member.getBorrowedBooks());
    }

    @Test
    public void testReturnBookWithoutBorrowing() {
        Member member = new Member("Alice");

        Exception exception = assertThrows(
                IllegalStateException.class,
                () -> member.returnBook()
        );

        assertEquals(
                "No books to return",
                exception.getMessage()
        );
    }

    @Test
    public void testFindBook() {
        Library library = new Library();

        Book book1 = new Book("1984", "Orwell");
        Book book2 = new Book("Harry Potter", "Rowling");

        library.addBook(book1);
        library.addBook(book2);

        Book foundBook = library.findBook("1984");

        assertNotNull(foundBook);
        assertEquals("1984", foundBook.getTitle());

        Book foundBook2 = library.findBook("harry potter");

        assertNotNull(foundBook2);

        Book notFound = library.findBook("Unknown");

        assertNull(notFound);
    }

    @Test
    public void testBookAvailability() {
        Library library = new Library();

        Book book = new Book("1984", "Orwell");

        library.addBook(book);

        assertTrue(library.isBookAvailable("1984"));

        book.borrow();

        assertFalse(library.isBookAvailable("1984"));

        assertFalse(library.isBookAvailable("Unknown"));
    }

    @Test
    public void testCountAvailableBooks() {
        Library library = new Library();

        Book book1 = new Book("1984", "Orwell");
        Book book2 = new Book("Harry Potter", "Rowling");
        Book book3 = new Book("Java", "James");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        book1.borrow();

        int availableBooks =
                LibraryUtils.countAvailableBooks(library);

        assertEquals(2, availableBooks);
    }
}