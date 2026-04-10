import javax.swing.*;

public class UserProfile extends JFrame {

    public UserProfile(String email) {

        setTitle("User Profile");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel welcome = new JLabel("WELCOME USER");
        welcome.setBounds(90, 30, 150, 25);
        add(welcome);

        JLabel emailLbl = new JLabel("Email: " + email);
        emailLbl.setBounds(50, 70, 200, 25);
        add(emailLbl);

    }
}
