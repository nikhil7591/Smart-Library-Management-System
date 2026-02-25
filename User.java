package SmartLIbrarySystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library user with borrowing history and preferences.
 */
public class User {
    private int id;
    private String name;
    private List<Book> borrowingHistory;
    private List<String> preferredAuthors;
    private List<String> preferredGenres;

    /**
     * Constructor to create a user with given details.
     *
     * @param id The unique identifier for the user
     * @param name The name of the user
     */
    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowingHistory = new ArrayList<>();
        this.preferredAuthors = new ArrayList<>();
        this.preferredGenres = new ArrayList<>();
    }

    /**
     * Adds a book to the user's borrowing history.
     *
     * @param book The book to add to history
     */
    public void addToBorrowingHistory(Book book) {
        borrowingHistory.add(book);

        // Update preferred authors based on borrowing history
        if (!preferredAuthors.contains(book.getAuthor())) {
            preferredAuthors.add(book.getAuthor());
        }
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Book> getBorrowingHistory() {
        return borrowingHistory;
    }

    public List<String> getPreferredAuthors() {
        return preferredAuthors;
    }

    public void addPreferredGenre(String genre) {
        if (!preferredGenres.contains(genre)) {
            preferredGenres.add(genre);
        }
    }

    public List<String> getPreferredGenres() {
        return preferredGenres;
    }

    /**
     * Returns string representation of the user.
     *
     * @return Formatted string with user details
     */
    @Override
    public String toString() {
        return "User ID: " + id +
                "\nName: " + name +
                "\nBooks borrowed: " + borrowingHistory.size() +
                "\nPreferred Authors: " + String.join(", ", preferredAuthors);
    }
}