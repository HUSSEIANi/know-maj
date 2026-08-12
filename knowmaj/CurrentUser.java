package knowmaj;

public class CurrentUser {
    private static CurrentUser instance;
    public int userID;
    public String userType; // "student" or "experienced"
    public String username;
    
    public String email;
    
    // Private constructor for singleton pattern
    private CurrentUser() {}
    
    // Get singleton instance
    public static CurrentUser getInstance() {
        if (instance == null) {
            instance = new CurrentUser();
        }
        return instance;
    }
    
    // Set current user for student login
    public void setCurrentStudent(int studentID, String username, String email) {
        this.userID = studentID;
        this.userType = "student";
        this.username = username;
        
        this.email = email;
    }
    
    // Set current user for experienced person login
    public void setCurrentExperiencedPerson(int expID, String username, String email) {
        this.userID = expID;
        this.userType = "experienced";
        this.username = username;
        
        this.email = email;
    }
    
    // Clear current user (logout)
    public void clearUser() {
        this.userID = 0;
        this.userType = null;
        this.username = null;
            
        this.email = null;
    }
    
    // Check if user is logged in
    public boolean isLoggedIn() {
        return userID > 0 && userType != null;
    }
    
    // Check if current user is a student
    public boolean isStudent() {
        return "student".equals(userType);
    }
    
    // Check if current user is an experienced person
    public boolean isExperienced() {
        return "experienced".equals(userType);
    }
    
    // Getters
    public int getUserID() {
        return userID;
    }
    
    public String getUserType() {
        return userType;
    }
    
    public String getFirstName() {
        return username;
    }
    
    
    
    public String getEmail() {
        return email;
    }
    
    @Override
    public String toString() {
        return "CurrentUser{" +
                "userID=" + userID +
                ", userType='" + userType + '\'' +
                ", Username='" + username + '\'' +
                
                ", email='" + email + '\'' +
                '}';
    }
}
