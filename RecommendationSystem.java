package SmartLIbrarySystem;

import java.util.*;
import java.util.stream.Collectors;

public class RecommendationSystem {
    private final LibrarySystem librarySystem;
    private final HashMap<Integer, User> users;
    private final HashMap<Integer, Integer> bookBorrowCount;
    private int nextUserId;

    public RecommendationSystem(LibrarySystem librarySystem) {
        this.librarySystem = librarySystem;
        this.users = new HashMap<>();
        this.bookBorrowCount = new HashMap<>();
        this.nextUserId = 1;


        addUser("Alice Johnson");
        addUser("Bob Smith");
        addUser("Carol Davis");
    }


    public void addUser(String name) {
        User newUser = new User(nextUserId++, name);
        users.put(newUser.getId(), newUser);
    }

    public User getUser(int id) {
        return users.get(id);
    }

    public User[] getAllUsers() {
        return users.values().toArray(new User[0]);
    }


    public void trackBookBorrowing(int userId, int bookId) {
        User user = users.get(userId);
        Book book = librarySystem.getBook(bookId);

        if (user == null || book == null) {
            return;
        }

        user.addToBorrowingHistory(book);

        // Update book popularity count
        bookBorrowCount.put(bookId, bookBorrowCount.getOrDefault(bookId, 0) + 1);

    }

    public List<Book> getPopularBooks(int limit) {
        // Sort book IDs by borrow count in descending order
        List<Integer> popularBookIds = bookBorrowCount.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .limit(limit)
                .toList();

        List<Book> popularBooks = new ArrayList<>();
        for (Integer bookId : popularBookIds) {
            Book book = librarySystem.getBook(bookId);
            if (book != null) {
                popularBooks.add(book);
            }
        }

        return popularBooks;
    }

    public List<Book> getRecommendationsForUser(int userId, int limit) {
        User user = users.get(userId);
        if (user == null) {
            return new ArrayList<>();
        }

        Set<Integer> alreadyBorrowedIds = user.getBorrowingHistory().stream()
                .map(Book::getId)
                .collect(Collectors.toSet());

        List<Book> recommendations = new ArrayList<>();

        for (String author : user.getPreferredAuthors()) {
            for (Book book : librarySystem.getAllAvailableBooks()) {
                if (book.getAuthor().equals(author) && !alreadyBorrowedIds.contains(book.getId())) {
                    recommendations.add(book);
                    if (recommendations.size() >= limit) {
                        return recommendations;
                    }
                }
            }
        }

        for (Book book : getPopularBooks(limit * 2)) { // Get more than needed to filter
            if (!alreadyBorrowedIds.contains(book.getId()) && !recommendations.contains(book)) {
                recommendations.add(book);
                if (recommendations.size() >= limit) {
                    return recommendations;
                }
            }
        }

        for (Book book : librarySystem.getAllAvailableBooks()) {
            if (!alreadyBorrowedIds.contains(book.getId()) && !recommendations.contains(book)) {
                recommendations.add(book);
                if (recommendations.size() >= limit) {
                    break;
                }
            }
        }

        return recommendations;
    }

    public List<Book> getSimilarBooks(int bookId, int limit) {
        Book targetBook = librarySystem.getBook(bookId);
        if (targetBook == null) {
            return new ArrayList<>();
        }

        List<Book> similarBooks = new ArrayList<>();

        for (Book book : librarySystem.getAllAvailableBooks()) {
            if (book.getId() != bookId && book.getAuthor().equals(targetBook.getAuthor())) {
                similarBooks.add(book);
                if (similarBooks.size() >= limit) {
                    return similarBooks;
                }
            }
        }

        if (similarBooks.size() < limit) {
            for (Book book : getPopularBooks(limit * 2)) {
                if (book.getId() != bookId && !similarBooks.contains(book)) {
                    similarBooks.add(book);
                    if (similarBooks.size() >= limit) {
                        break;
                    }
                }
            }
        }

        return similarBooks;
    }

    public List<Book> getTrendingBooks(int limit) {
        Book[] borrowedBooks = librarySystem.getBorrowedBooks();
        List<Book> trendingBooks = new ArrayList<>();

        for (Book book : borrowedBooks) {
            if (!trendingBooks.contains(book)) {
                trendingBooks.add(book);
                if (trendingBooks.size() >= limit) {
                    break;
                }
            }
        }

        if (trendingBooks.size() < limit) {
            Book[] returnedBooks = librarySystem.getRecentlyReturnedBooks();
            for (Book book : returnedBooks) {
                if (!trendingBooks.contains(book)) {
                    trendingBooks.add(book);
                    if (trendingBooks.size() >= limit) {
                        break;
                    }
                }
            }
        }

        return trendingBooks;
    }

    public String getUserCount() {
        return String.valueOf(users.size());
    }


    public boolean addUser(int userId, String name) {
        User newUser = new User(userId, name);
        users.put(userId, newUser);
        // Update nextUserId if needed
        if (userId >= nextUserId) {
            nextUserId = userId + 1;
        }
        return true;
    }

    public User[] getMostActiveUsers(int limit) {
        // Sort users by borrowing history size in descending order
        List<User> activeUsers = users.values().stream()
                .sorted(Comparator.comparingInt(u -> -u.getBorrowingHistory().size()))
                .limit(limit)
                .toList();

        return activeUsers.toArray(new User[0]);
    }

    public Book[] getRecommendedBooks(int userId, int limit) {
        List<Book> recommendations = getRecommendationsForUser(userId, limit);
        return recommendations.toArray(new Book[0]);
    }
}