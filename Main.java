package SmartLIbrarySystem;
import java.util.Scanner;
import java.util.List;

import static SmartLIbrarySystem.ConsoleUtils.*;
import static SmartLIbrarySystem.LoginScreen.*;

public class Main {
    private static final LibrarySystem library = new LibrarySystem();
    private static final Scanner scanner = new Scanner(System.in);
    private static final Authentication auth = LoginScreen.getAuth();
    private static int currentUserId = 1; 

    public static void main(String[] args) {
        loadingScreen("SMART LIBRARY MANAGEMENT SYSTEM", BRIGHT_CYAN);

        LoginScreen.showWelcomeScreen();

        if (auth.getCurrentRole().equals("user")) {
            currentUserId = auth.getCurrentUserId();
        }

        boolean exit = false;

        while (!exit) {
            displayMainMenu();
            int choice = getIntInput(YELLOW + "Enter your choice: " + RESET);

            switch (choice) {
                case 1:
                    header("BOOK MANAGEMENT", GREEN);
                    handleBookManagement();
                    break;
                case 2:
                    header("BORROW / RETURN", CYAN);
                    handleBorrowReturn();
                    break;
                case 3:
                    header("BOOK RECOMMENDATIONS", PURPLE);
                    handleRecommendations();
                    break;
                case 4:
                    header("USER MANAGEMENT", BLUE);
                    handleUserManagement();
                    break;
                case 5:
                    header("LIBRARY STATISTICS", GREEN);
                    displayStatistics();
                    break;
                case 6:
                    if (auth.isAuthenticated()) {
                        auth.logout();
                        success("Successfully logged out!");
                        LoginScreen.showWelcomeScreen();
                        if (!auth.isAuthenticated() && auth.getCurrentRole().equals("guest")) {
                            continue;
                        }
                    } else {
                        exit = true;
                    }
                    break;
                case 7:
                    exit = true;
                    break;
                default:
                    error("Invalid choice. Please try again.");
            }
        }

        clearConsole();
        centerColorText(BOLD + "Thank you for using the Smart Library Management System!" + RESET, BRIGHT_GREEN);
        scanner.close();
    }

    private static void displayMainMenu() {
        User currentUser = library.getRecommendationSystem().getUser(currentUserId);
        String userName = currentUser != null ? currentUser.getName() : "Guest";
        String role = auth.isAdmin() ? "ADMIN" : (auth.isAuthenticated() ? "USER" : "GUEST");

        header("MAIN MENU", BRIGHT_CYAN);

        String statusBox = "Current User: " + userName +
                "\nUser ID: " + currentUserId +
                "\nRole: " + role +
                "\nStatus: " + (auth.isAuthenticated() ? "Logged In" : "Guest Access");

        boxedText(statusBox, BRIGHT_WHITE);
        System.out.println();

        menuItem(1, "Book Management", GREEN);
        menuItem(2, "Borrow/Return Books", CYAN);
        menuItem(3, "Book Recommendations", PURPLE);
        menuItem(4, "User Management", BLUE);
        menuItem(5, "View Statistics", BRIGHT_GREEN);

        if (auth.isAuthenticated()) {
            menuItem(6, "Logout", YELLOW);
            menuItem(7, "Exit", RED);
        } else {
            menuItem(6, "Exit", RED);
        }

        System.out.println();
    }

    private static void handleBookManagement() {
        boolean isAdmin = auth.isAdmin();
        boolean back = false;

        while (!back) {
            header("BOOK MANAGEMENT", GREEN);

            menuItem(1, "View All Books", BRIGHT_WHITE);
            menuItem(2, "View Available Books", BRIGHT_WHITE);

            if (isAdmin) {
                menuItem(3, "Add New Book", BRIGHT_WHITE);
                menuItem(4, "Update Book", BRIGHT_WHITE);
                menuItem(5, "Delete Book", BRIGHT_WHITE);
                menuItem(6, "Back to Main Menu", YELLOW);
            } else {
                menuItem(3, "Back to Main Menu", YELLOW);
            }

            int choice = getIntInput("Enter your choice: ");

            if (isAdmin) {
                switch (choice) {
                    case 1:
                        viewAllBooks();
                        break;
                    case 2:
                        viewAvailableBooks();
                        break;
                    case 3:
                        addBook();
                        break;
                    case 4:
                        updateBook();
                        break;
                    case 5:
                        deleteBook();
                        break;
                    case 6:
                        back = true;
                        break;
                    default:
                        error("Invalid choice. Please try again.");
                }
            } else {
                switch (choice) {
                    case 1:
                        viewAllBooks();
                        break;
                    case 2:
                        viewAvailableBooks();
                        break;
                    case 3:
                        back = true;
                        break;
                    default:
                        error("Invalid choice. Please try again.");
                }
            }
        }
    }

    private static void handleBorrowReturn() {
        boolean back = false;

        while (!back) {
            header("BORROW/RETURN BOOKS", CYAN);

            User user = library.getRecommendationSystem().getUser(currentUserId);
            String userName = user != null ? user.getName() : "Guest";

            centerColorText("Current User: " + userName, BRIGHT_WHITE);
            System.out.println();

            menuItem(1, "View Available Books", BRIGHT_WHITE);
            menuItem(2, "Borrow a Book", BRIGHT_WHITE);
            menuItem(3, "Return a Book", BRIGHT_WHITE);
            menuItem(4, "View Borrowed Books", BRIGHT_WHITE);
            menuItem(5, "View Recently Returned Books", BRIGHT_WHITE);
            menuItem(6, "Back to Main Menu", YELLOW);

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    viewAvailableBooks();
                    break;
                case 2:
                    borrowBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    viewBorrowedBooks();
                    break;
                case 5:
                    viewReturnedBooks();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    error("Invalid choice. Please try again.");
            }
        }
    }

    private static void handleRecommendations() {
        boolean back = false;

        while (!back) {
            header("BOOK RECOMMENDATIONS", PURPLE);

            User user = library.getRecommendationSystem().getUser(currentUserId);
            String userName = user != null ? user.getName() : "Guest";

            centerColorText("Current User: " + userName, BRIGHT_WHITE);
            System.out.println();

            menuItem(1, "Get Personalized Recommendations", BRIGHT_WHITE);
            menuItem(2, "View Trending Books", BRIGHT_WHITE);
            menuItem(3, "View Popular Books", BRIGHT_WHITE);
            menuItem(4, "Find Similar Books", BRIGHT_WHITE);
            menuItem(5, "Back to Main Menu", YELLOW);

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    getPersonalizedRecommendations();
                    break;
                case 2:
                    viewTrendingBooks();
                    break;
                case 3:
                    viewPopularBooks();
                    break;
                case 4:
                    findSimilarBooks();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    error("Invalid choice. Please try again.");
            }
        }
    }

    private static void handleUserManagement() {
        boolean back = false;

        while (!back) {
            header("USER MANAGEMENT", BLUE);

            if (auth.isAdmin()) {
                menuItem(1, "Add New User", BRIGHT_WHITE);
                menuItem(2, "View All Users", BRIGHT_WHITE);
                menuItem(3, "Switch Current User", BRIGHT_WHITE);
                menuItem(4, "View User's Borrowing History", BRIGHT_WHITE);
                menuItem(5, "Back to Main Menu", YELLOW);
            } else {
                menuItem(1, "View My Profile", BRIGHT_WHITE);
                menuItem(2, "View My Borrowing History", BRIGHT_WHITE);
                menuItem(3, "Back to Main Menu", YELLOW);
            }

            int choice = getIntInput("Enter your choice: ");

            if (auth.isAdmin()) {
                switch (choice) {
                    case 1:
                        addUser();
                        break;
                    case 2:
                        viewAllUsers();
                        break;
                    case 3:
                        switchUser();
                        break;
                    case 4:
                        viewUserBorrowingHistory();
                        break;
                    case 5:
                        back = true;
                        break;
                    default:
                        error("Invalid choice. Please try again.");
                }
            } else {
                switch (choice) {
                    case 1:
                        viewUserProfile();
                        break;
                    case 2:
                        viewMyBorrowingHistory();
                        break;
                    case 3:
                        back = true;
                        break;
                    default:
                        error("Invalid choice. Please try again.");
                }
            }
        }
    }

    private static void displayStatistics() {
        header("LIBRARY STATISTICS", GREEN);

        String stats = "Total books: " + library.getTotalBookCount() +
                "\nAvailable books: " + library.getAvailableBookCount() +
                "\nBorrowed books: " + library.getBorrowedBookCount() +
                "\nBooks in borrowing queue: " + library.getBorrowedBooks().length +
                "\nBooks in return stack: " + library.getRecentlyReturnedBooks().length +
                "\nTotal users: " + library.getRecommendationSystem().getUserCount() +
                "\nTotal transactions: " + library.getTransactionCount();

        boxedText(stats, BRIGHT_WHITE);

        System.out.println("\n" + BRIGHT_GREEN + "Most Popular Books:" + RESET);
        Book[] popularBooks = library.getRecommendationSystem().getPopularBooks(5).toArray(new Book[0]);
        displayBooks(popularBooks);

        System.out.println("\n" + BRIGHT_YELLOW + "Most Active Users:" + RESET);
        User[] activeUsers = library.getRecommendationSystem().getMostActiveUsers(5);
        displayUsers(activeUsers);

        pressEnterToContinue();
    }

    private static void viewAllBooks() {
        header("ALL BOOKS", GREEN);

        Book[] books = library.getAllBooks();

        if (books.length == 0) {
            info("No books in the library system.");
            pressEnterToContinue();
            return;
        }

        displayBooks(books);
        pressEnterToContinue();
    }

    private static void viewAvailableBooks() {
        header("AVAILABLE BOOKS", GREEN);

        Book[] books = library.getAvailableBooks();

        if (books.length == 0) {
            info("No available books in the library system.");
            pressEnterToContinue();
            return;
        }

        displayBooks(books);
        pressEnterToContinue();
    }

    private static void addBook() {
        header("ADD NEW BOOK", GREEN);

        if (!auth.isAdmin()) {
            error("Admin privileges required to add books!");
            return;
        }

        System.out.print(BRIGHT_WHITE + "Enter title: " + RESET);
        String title = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Enter author: " + RESET);
        String author = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Enter genre: " + RESET);
        String genre = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Enter publication year: " + RESET);
        int year = getIntInput("");

        boolean result = library.addBook(title, author).isAvailable();

        if (result) {
            success("Book added successfully!");
        } else {
            error("Failed to add book. Please try again.");
        }

        pressEnterToContinue();
    }

    private static void updateBook() {
        header("UPDATE BOOK", GREEN);

        if (!auth.isAdmin()) {
            error("Admin privileges required to update books!");
            return;
        }

        viewAllBooks();

        System.out.print(BRIGHT_WHITE + "Enter book ID to update: " + RESET);
        int bookId = getIntInput("");

        Book book = library.getBookById(bookId);

        if (book == null) {
            error("Book not found with ID: " + bookId);
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_CYAN + "Updating Book: " + book.getTitle() + RESET);

        System.out.print(BRIGHT_WHITE + "Enter new title (leave blank to keep current): " + RESET);
        String title = scanner.nextLine();
        if (title.isEmpty()) {
            title = book.getTitle();
        }

        System.out.print(BRIGHT_WHITE + "Enter new author (leave blank to keep current): " + RESET);
        String author = scanner.nextLine();
        if (author.isEmpty()) {
            author = book.getAuthor();
        }

        System.out.print(BRIGHT_WHITE + "Enter new genre (leave blank to keep current): " + RESET);
        String genre = scanner.nextLine();
        if (genre.isEmpty()) {
            genre = book.getGenre();
        }

        System.out.print(BRIGHT_WHITE + "Enter new publication year (0 to keep current): " + RESET);
        int year = getIntInput("");
        if (year == 0) {
            year = book.getPublicationYear();
        }

        boolean result = library.updateBook(bookId, title, author);

        if (result) {
            success("Book updated successfully!");
        } else {
            error("Failed to update book. Please try again.");
        }

        pressEnterToContinue();
    }

    private static void deleteBook() {
        header("DELETE BOOK", GREEN);

        if (!auth.isAdmin()) {
            error("Admin privileges required to delete books!");
            return;
        }

        viewAllBooks();

        System.out.print(BRIGHT_WHITE + "Enter book ID to delete: " + RESET);
        int bookId = getIntInput("");

        Book book = library.getBookById(bookId);

        if (book == null) {
            error("Book not found with ID: " + bookId);
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_RED + "Are you sure you want to delete: " +
                book.getTitle() + " by " + book.getAuthor() + "?" + RESET);

        System.out.print(BRIGHT_WHITE + "Type 'YES' to confirm: " + RESET);
        String confirm = scanner.nextLine();

        if (!confirm.equals("YES")) {
            info("Deletion cancelled.");
            pressEnterToContinue();
            return;
        }

        boolean result = library.deleteBook(bookId);

        if (result) {
            success("Book deleted successfully!");
        } else {
            error("Failed to delete book. The book may be currently borrowed.");
        }

        pressEnterToContinue();
    }


    private static void borrowBook() {
        header("BORROW A BOOK", CYAN);

        if (!auth.isAuthenticated()) {
            error("You must be logged in to borrow books!");
            pressEnterToContinue();
            return;
        }

        Book[] availableBooks = library.getAvailableBooks();

        if (availableBooks.length == 0) {
            info("No available books to borrow.");
            pressEnterToContinue();
            return;
        }

        displayBooks(availableBooks);

        System.out.print(BRIGHT_WHITE + "Enter book ID to borrow: " + RESET);
        int bookId = getIntInput("");

        boolean result = library.borrowBook(bookId, currentUserId);

        if (result) {
            success("Book borrowed successfully!");
        } else {
            error("Failed to borrow book. The book may not be available.");
        }

        pressEnterToContinue();
    }

    private static void returnBook() {
        header("RETURN A BOOK", CYAN);

        if (!auth.isAuthenticated()) {
            error("You must be logged in to return books!");
            pressEnterToContinue();
            return;
        }

        Book[] borrowedBooks = library.getBorrowedBooksByUser(currentUserId);

        if (borrowedBooks.length == 0) {
            info("You have no books to return.");
            pressEnterToContinue();
            return;
        }

        displayBooks(borrowedBooks);

        System.out.print(BRIGHT_WHITE + "Enter book ID to return: " + RESET);
        int bookId = getIntInput("");

        boolean result = library.returnBook(bookId, currentUserId);

        if (result) {
            success("Book returned successfully!");
        } else {
            error("Failed to return book. You may not have borrowed this book.");
        }

        pressEnterToContinue();
    }

    private static void viewBorrowedBooks() {
        header("YOUR BORROWED BOOKS", CYAN);

        Book[] borrowedBooks = library.getBorrowedBooksByUser(currentUserId);

        if (borrowedBooks.length == 0) {
            info("You currently have no borrowed books.");
            pressEnterToContinue();
            return;
        }

        displayBooks(borrowedBooks);
        pressEnterToContinue();
    }


    private static void viewReturnedBooks() {
        header("RECENTLY RETURNED BOOKS", CYAN);

        Book[] returnedBooks = library.getRecentlyReturnedBooks();

        if (returnedBooks.length == 0) {
            info("No recently returned books.");
            pressEnterToContinue();
            return;
        }

        displayBooks(returnedBooks);
        pressEnterToContinue();
    }


    private static void getPersonalizedRecommendations() {
        header("PERSONALIZED RECOMMENDATIONS", PURPLE);

        if (!auth.isAuthenticated()) {
            info("Log in to get personalized recommendations based on your reading history.");
            pressEnterToContinue();
            return;
        }

        Book[] recommendations = library.getRecommendationSystem().getRecommendedBooks(currentUserId, 5);

        if (recommendations.length == 0) {
            info("No recommendations available. Try borrowing more books to get recommendations.");
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_PURPLE + "Based on your reading history, you might enjoy:" + RESET);
        displayBooks(recommendations);
        pressEnterToContinue();
    }

    private static void viewTrendingBooks() {
        header("TRENDING BOOKS", PURPLE);

        Book[] trendingBooks = library.getRecommendationSystem().getTrendingBooks(5).toArray(new Book[0]);

        if (trendingBooks.length == 0) {
            info("No trending books available.");
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_PURPLE + "Currently trending books in the library:" + RESET);
        displayBooks(trendingBooks);
        pressEnterToContinue();
    }


    private static void viewPopularBooks() {
        header("POPULAR BOOKS", PURPLE);

        Book[] popularBooks = library.getRecommendationSystem().getPopularBooks(5).toArray(new Book[0]);

        if (popularBooks.length == 0) {
            info("No popular books available.");
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_PURPLE + "Most popular books of all time:" + RESET);
        displayBooks(popularBooks);
        pressEnterToContinue();
    }

    private static void findSimilarBooks() {
        header("FIND SIMILAR BOOKS", PURPLE);

        viewAllBooks();

        System.out.print(BRIGHT_WHITE + "Enter book ID to find similar books: " + RESET);
        int bookId = getIntInput("");

        Book book = library.getBookById(bookId);

        if (book == null) {
            error("Book not found with ID: " + bookId);
            pressEnterToContinue();
            return;
        }

        Book[] similarBooks = library.getRecommendationSystem().getSimilarBooks(bookId, 5).toArray(new Book[0]);

        if (similarBooks.length == 0) {
            info("No similar books found for: " + book.getTitle());
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_PURPLE + "Books similar to " + book.getTitle() + ":" + RESET);
        displayBooks(similarBooks);
        pressEnterToContinue();
    }

    private static void addUser() {
        header("ADD NEW USER", BLUE);

        if (!auth.isAdmin()) {
            error("Admin privileges required to add users!");
            return;
        }

        System.out.print(BRIGHT_WHITE + "Enter username: " + RESET);
        String username = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Enter password: " + RESET);
        String password = scanner.nextLine();

        System.out.print(BRIGHT_WHITE + "Enter user's full name: " + RESET);
        String name = scanner.nextLine();

        int nextUserId = Integer.parseInt(library.getRecommendationSystem().getUserCount() + 1);

        boolean authResult = auth.addUser(username, password, nextUserId);

        if (!authResult) {
            error("Failed to add user to authentication system. Username may already exist.");
            pressEnterToContinue();
            return;
        }

        boolean userResult = library.getRecommendationSystem().addUser(nextUserId, name);

        if (userResult) {
            success("User added successfully! User ID: " + nextUserId);
        } else {
            error("Failed to add user to recommendation system.");
            // Should revert auth addition here in a real system
        }

        pressEnterToContinue();
    }

    private static void viewAllUsers() {
        header("ALL USERS", BLUE);

        if (!auth.isAdmin()) {
            error("Admin privileges required to view all users!");
            pressEnterToContinue();
            return;
        }

        User[] users = library.getRecommendationSystem().getAllUsers();

        if (users.length == 0) {
            info("No users in the system.");
            pressEnterToContinue();
            return;
        }

        displayUsers(users);
        pressEnterToContinue();
    }

    private static void switchUser() {
        header("SWITCH USER", BLUE);

        if (!auth.isAdmin()) {
            error("Admin privileges required to switch users!");
            pressEnterToContinue();
            return;
        }

        User[] users = library.getRecommendationSystem().getAllUsers();

        if (users.length == 0) {
            info("No users in the system.");
            pressEnterToContinue();
            return;
        }

        displayUsers(users);

        System.out.print(BRIGHT_WHITE + "Enter user ID to switch to: " + RESET);
        int userId = getIntInput("");

        User user = library.getRecommendationSystem().getUser(userId);

        if (user == null) {
            error("User not found with ID: " + userId);
            pressEnterToContinue();
            return;
        }

        currentUserId = userId;
        success("Switched to user: " + user.getName() + " (ID: " + userId + ")");
        pressEnterToContinue();
    }

    private static void viewUserBorrowingHistory() {
        header("USER BORROWING HISTORY", BLUE);

        if (!auth.isAdmin()) {
            error("Admin privileges required to view user history!");
            pressEnterToContinue();
            return;
        }

        User[] users = library.getRecommendationSystem().getAllUsers();

        if (users.length == 0) {
            info("No users in the system.");
            pressEnterToContinue();
            return;
        }

        displayUsers(users);

        System.out.print(BRIGHT_WHITE + "Enter user ID to view history: " + RESET);
        int userId = getIntInput("");

        User user = library.getRecommendationSystem().getUser(userId);

        if (user == null) {
            error("User not found with ID: " + userId);
            pressEnterToContinue();
            return;
        }

        List<Book> borrowingHistory = library.getUserBorrowingHistory(userId);

        if (borrowingHistory.isEmpty()) {
            info("No borrowing history for user: " + user.getName());
            pressEnterToContinue();
            return;
        }

        header("BORROWING HISTORY FOR " + user.getName().toUpperCase(), BLUE);

        for (Book book : borrowingHistory) {
            System.out.println(BRIGHT_BLUE + "- " + book.getTitle() + " by " + book.getAuthor() + RESET);
        }

        pressEnterToContinue();
    }

    private static void viewUserProfile() {
        header("YOUR PROFILE", BLUE);

        if (!auth.isAuthenticated()) {
            error("You must be logged in to view your profile!");
            pressEnterToContinue();
            return;
        }

        User user = library.getRecommendationSystem().getUser(currentUserId);

        if (user == null) {
            error("User profile not found.");
            pressEnterToContinue();
            return;
        }

        String profile = "User ID: " + currentUserId +
                "\nName: " + user.getName() +
                "\nBooks Borrowed: " + library.getBorrowedBooksByUser(currentUserId).length +
                "\nTotal Borrowing History: " + library.getUserBorrowingHistory(currentUserId).size();

        boxedText(profile, BRIGHT_BLUE);
        pressEnterToContinue();
    }

    private static void viewMyBorrowingHistory() {
        header("YOUR BORROWING HISTORY", BLUE);

        if (!auth.isAuthenticated()) {
            error("You must be logged in to view your borrowing history!");
            pressEnterToContinue();
            return;
        }

        List<Book> borrowingHistory = library.getUserBorrowingHistory(currentUserId);

        if (borrowingHistory.isEmpty()) {
            info("You have no borrowing history.");
            pressEnterToContinue();
            return;
        }

        System.out.println(BRIGHT_BLUE + "Your borrowing history:" + RESET);

        for (Book book : borrowingHistory) {
            System.out.println(BRIGHT_BLUE + "- " + book.getTitle() + " by " + book.getAuthor() + RESET);
        }

        pressEnterToContinue();
    }

    private static void displayBooks(Book[] books) {
        if (books == null || books.length == 0) {
            info("No books to display.");
            return;
        }

        System.out.println(BRIGHT_WHITE + String.format("%-5s %-30s %-20s %-15s %-10s %-10s",
                "ID", "Title", "Author", "Genre", "Year", "Status") + RESET);
        System.out.println(BRIGHT_WHITE + "-".repeat(95) + RESET);

        for (Book book : books) {
            String status = book.isAvailable() ? "Available" : "Borrowed";
            System.out.printf("%-5d %-30s %-20s %-15s %-10d %-10s%n",
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getGenre(),
                    book.getPublicationYear(),
                    status);
        }
    }
    private static void displayUsers(User[] users) {
        if (users == null || users.length == 0) {
            info("No users to display.");
            return;
        }

        System.out.println(BRIGHT_WHITE + String.format("%-5s %-25s %-15s %-20s",
                "ID", "Name", "Books Borrowed", "Preferred Authors") + RESET);
        System.out.println(BRIGHT_WHITE + "-".repeat(65) + RESET);

        for (User user : users) {
            System.out.printf("%-5d %-25s %-15d %-20s%n",
                    user.getId(),
                    user.getName(),
                    user.getBorrowingHistory().size(),
                    String.join(", ", user.getPreferredAuthors()));
        }
    }
}