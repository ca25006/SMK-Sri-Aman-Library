package module1;

public abstract class UserRecord {
    private String userId;
    private String fullName;
    private String email;
    private String accountRole;
    private String accountStatus;
    private String password; 
    
    private int booksBorrowed;
    private int libraryVisits;
    private int daysLate;
    private double topsisScore;

   
    public UserRecord(String userId, String fullName, String email, String accountRole, String accountStatus, String password) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.accountRole = accountRole;
        this.accountStatus = accountStatus;
        this.password = password;
    }

  
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAccountRole() { return accountRole; }
    public void setAccountRole(String accountRole) { this.accountRole = accountRole; }

    public String getAccountStatus() { return accountStatus; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public int getBooksBorrowed() { return booksBorrowed; }
    public void setBooksBorrowed(int books) { this.booksBorrowed = books; }

    public int getLibraryVisits() { return libraryVisits; }
    public void setLibraryVisits(int visits) { this.libraryVisits = visits; }

    public int getDaysLate() { return daysLate; }
    public void setDaysLate(int late) { this.daysLate = late; }

    public double getTopsisScore() { return topsisScore; }
    public void setTopsisScore(double score) { this.topsisScore = score; }
}