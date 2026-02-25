package SmartLIbrarySystem;
import java.util.*;

public class LibrarySystem {
    private final HashMap<Integer, Book> books;
    private final Queue<Book> borrowedBooks;
    private final Stack<Book> returnedBooks;
    private int nextId;
    private final RecommendationSystem recommendationSystem;

    public LibrarySystem() {
        books = new HashMap<>();
        borrowedBooks = new LinkedList<>();
        returnedBooks = new Stack<>();
        nextId = 1;

        // Add some sample books for testing
        addBook("To Kill a Mockingbird", "Harper Lee");
        addBook("1984", "George Orwell");
        addBook("The Great Gatsby", "F. Scott Fitzgerald");
        addBook("Pride and Prejudice", "Jane Austen");
        addBook("The Catcher in the Rye", "J.D. Salinger");

        recommendationSystem = new RecommendationSystem(this);
    }

    public RecommendationSystem getRecommendationSystem() {
        return recommendationSystem;
    }

    public Book addBook(String title, String author) {
        Book newBook = new Book(nextId++, title, author);
        books.put(newBook.getId(), newBook);
        return newBook;
    }


    public Book getBook(int id) {
        return books.get(id);
    }

    public boolean updateBook(int id, String title, String author) {
        Book book = books.get(id);
        if (book == null) {
            return false;
        }

        if (title != null && !title.isEmpty()) {
            book.setTitle(title);
        }

        if (author != null && !author.isEmpty()) {
            book.setAuthor(author);
        }

        return true;
    }

    public boolean deleteBook(int id) {
        if (!books.containsKey(id)) {
            return false;
        }

        books.remove(id);
        return true;
    }

    public boolean borrowBook(int id) {
        Book book = books.get(id);
        if (book == null || !book.isAvailable()) {
            return false;
        }

        book.setAvailable(false);
        borrowedBooks.add(book);  // Add to Queue
        return true;
    }

    public boolean borrowBookForUser(int bookId, int userId) {
        if (borrowBook(bookId)) {
            // Track the borrowing in the recommendation system
            recommendationSystem.trackBookBorrowing(userId, bookId);
            return true;
        }
        return false;
    }

    public boolean returnBook(int id, int currentUserId) {
        Book book = books.get(id);
        if (book == null || book.isAvailable()) {
            return false;
        }

        book.setAvailable(true);
        returnedBooks.push(book);  // Add to Stack
        return true;
    }
    
    public Book[] getAllAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .toArray(Book[]::new);
    }
    
    public Book[] getAllBooks() {
        return books.values().toArray(new Book[0]);
    }
    
    public Book[] getBorrowedBooks() {
        return borrowedBooks.toArray(new Book[0]);
    }

    public Book[] getRecentlyReturnedBooks() {
        Book[] returnedArray = new Book[returnedBooks.size()];
        Stack<Book> tempStack = new Stack<>();

        tempStack.addAll(returnedBooks);


        for (int i = 0; i < returnedArray.length; i++) {
            if (!tempStack.isEmpty()) {
                returnedArray[i] = tempStack.pop();
            }
        }

        return returnedArray;
    }
    
    public int getTotalBookCount() {
        return books.size();
    }
    
    public int getAvailableBookCount() {
        return (int) books.values().stream()
                .filter(Book::isAvailable)
                .count();
    }

    public int getBorrowedBookCount() {
        return (int) books.values().stream()
                .filter(book -> !book.isAvailable())
                .count();
    }
    
    public List<Book> getRecommendationsForUser(int userId, int limit) {
        return recommendationSystem.getRecommendationsForUser(userId, limit);
    }
    
    public List<Book> getSimilarBooks(int bookId, int limit) {
        return recommendationSystem.getSimilarBooks(bookId, limit);
    }
    
    public List<Book> getTrendingBooks(int limit) {
        return recommendationSystem.getTrendingBooks(limit);
    }

    public List<Book> getPopularBooks(int limit) {
        return recommendationSystem.getPopularBooks(limit);
    }

    public String getTransactionCount() {
        // Number of transactions can be estimated as the sum of borrowed and returned books
        return String.valueOf(borrowedBooks.size() + returnedBooks.size());
    }

    public Book[] getAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .toArray(Book[]::new);
    }

    public Book[] getBorrowedBooksByUser(int userId) {
        List<Book> userBorrowedBooks = new LinkedList<>();

        for (Book book : books.values()) {
            if (!book.isAvailable()) {
                userBorrowedBooks.add(book);
            }
        }

        return userBorrowedBooks.toArray(new Book[0]);
    }
    public Book getBookById(int bookId) {
        return books.get(bookId);
    }

    public List<Book> getUserBorrowingHistory(int userId) {
        User user = recommendationSystem.getUser(userId);
        if (user == null) {
            return new ArrayList<>();
        }

        return user.getBorrowingHistory();
    }

    public boolean addBook(String title, String author, String genre, int publicationYear) {
        try {
            Book newBook = new Book(nextId++, title, author, genre, publicationYear);
            books.put(newBook.getId(), newBook);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean updateBook(int id, String title, String author, String genre, int publicationYear) {
        Book book = books.get(id);
        if (book == null) return false;

        if (genre != null && !genre.isEmpty()) book.setGenre(genre);
        if (publicationYear > 0) book.setPublicationYear(publicationYear);

        if (title != null && !title.isEmpty()) {
            book.setTitle(title);
        }

        if (author != null && !author.isEmpty()) {
            book.setAuthor(author);
        }
        return true;
    }

    public boolean borrowBook(int bookId, int userId) {
        if (borrowBook(bookId)) {

            recommendationSystem.trackBookBorrowing(userId, bookId);
            return true;
        }
        return false;
    }



}