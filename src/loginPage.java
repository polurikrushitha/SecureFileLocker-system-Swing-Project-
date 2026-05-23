import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class loginPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public loginPage() {

        setTitle("Secure File Locker");

        setSize(350, 250);

        setLayout(new FlowLayout());

        // Username Label and Field
        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField(20);

        // Password Label and Field
        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField(20);

        // Buttons
        JButton registerBtn = new JButton("Register");
        JButton loginBtn = new JButton("Login");

        // Add Components
        add(userLabel);
        add(usernameField);

        add(passLabel);
        add(passwordField);

        add(registerBtn);
        add(loginBtn);

        // Register Button Action
        registerBtn.addActionListener(e -> register());

        // Login Button Action
        loginBtn.addActionListener(e -> login());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    // REGISTER METHOD
    void register() {

        String user = usernameField.getText();

        String pass =
                new String(passwordField.getPassword());

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, user);

            pst.setString(2, pass);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Registered Successfully ✅");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // LOGIN METHOD
    void login() {

        String user = usernameField.getText();

        String pass =
                new String(passwordField.getPassword());

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, user);

            pst.setString(2, pass);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful ✅");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password ❌");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        new loginPage();
    }
}