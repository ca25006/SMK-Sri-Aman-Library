package module1;

public class StudentUser extends UserRecord {
    
    public StudentUser(String userId, String fullName, String email, String accountStatus, String password) {
        super(userId, fullName, email, "Student", accountStatus, password);
    }
}