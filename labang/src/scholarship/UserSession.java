package scholarship;

public class UserSession {
    // -------------------------
    // User session variables
    // -------------------------
    private static int userId;
    private static String username;
    private static String email;
    private static String status;
    private static String role;  // <-- add this
    private static String profilePicPath;

    // -------------------------
    // Set full user session
    // -------------------------
    public static void setSession(int id, String u, String e, String s, String r) {
        userId = id;
        username = u;
        email = e;
        status = s;
        role = r;  // <-- store role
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

    public static String getStatus() {
        return status;
    }

    public static String getRole() {
        return role;  // <-- getter for role
    }

    public static String getProfilePicPath() {
        return profilePicPath;
    }

    public static void setProfilePicPath(String path) {
        profilePicPath = path;
    }
    public static void setUsername(String username) {
        UserSession.username = username;
    }
    // -------------------------
    // Check login / status
    // -------------------------
    public static boolean isLoggedIn() {
        return email != null && !email.isEmpty();
    }

    public static boolean isActive() {
        return status != null && status.equalsIgnoreCase("active");
    }

    public static boolean isAdmin() {
        return role != null && role.equalsIgnoreCase("admin");  // <-- admin check
    }

    public static boolean isValidSession() {
        return isLoggedIn() && isActive();
    }

    // -------------------------
    // Clear session / logout
    // -------------------------
    public static void clear() {
        userId = 0;
        username = null;
        email = null;
        status = null;
        role = null;
        profilePicPath = null;
    }

   
    }
