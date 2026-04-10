package scholarship;

public class adminsession {

    // -------------------------
    // Session variables
    // -------------------------
    private static int userId;
    private static String username;
    private static String email;
    private static String role;
    private static String status;
    public static boolean isLoggedIn = false; // keep your original variable
    public static String profilePicPath;

    // -------------------------
    // Set full session
    // -------------------------
    public static void setSession(int id, String username, String email, String status, String role) {
        userId = id;
        adminsession.username = username;
        adminsession.email = email;
        adminsession.status = status;
        adminsession.role = role;

        // update isLoggedIn automatically
        isLoggedIn = (email != null && !email.isEmpty());
    }

    // -------------------------
    // Getters
    // -------------------------
    public static int getUserId() {
        return userId;
    }

    public static String getUsername() {
        return username;
    }

    public static String getEmail() {
        return email;
    }

    public static String getRole() {
        return role;
    }

    public static String getStatus() {
        return status;
    }

    public static String getProfilePicPath() {
        return profilePicPath;
    }

    // -------------------------
    // Setters (for Edit Profile)
    // -------------------------
    public static void setUserId(int id) {
        userId = id;
    }

    public static void setUsername(String u) {
        username = u;
    }

    public static void setEmail(String e) {
        email = e;
    }

    public static void setProfilePicPath(String path) {
        profilePicPath = path;
    }

    // -------------------------
    // Login / Status checks
    // -------------------------
    public static boolean isLoggedIn() {
        // keep your logic: check email not null/empty
        return email != null && !email.isEmpty();
    }

    public static boolean isAdmin() {
        return role != null && role.equalsIgnoreCase("admin");
    }

    public static boolean isUser() {
        return role != null && role.equalsIgnoreCase("user");
    }

    public static boolean isActive() {
        return status != null && status.equalsIgnoreCase("active");
    }

    public static boolean isValidSession() {
        // combine login and active status
        return isLoggedIn() && isActive();
    }

    // -------------------------
    // Clear session / logout
    // -------------------------
    public static void clear() {
        userId = 0;
        username = null;
        email = null;
        role = null;
        status = null;
        profilePicPath = null;
        isLoggedIn = false; // reset your boolean
    }
}