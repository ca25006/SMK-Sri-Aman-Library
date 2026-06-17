package module1;

public class LibrarianUser extends UserRecord {
    
    public LibrarianUser(String userId, String fullName, String email, String accountStatus, String password) {
        super(userId, fullName, email, "Librarian", accountStatus, password);
    }
}