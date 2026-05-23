import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Dashboard extends JFrame {

    File selectedFile;

    public Dashboard() {

        setTitle("Secure File Locker");
        setSize(500, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Secure File Locker");
        title.setBounds(150, 20, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);

        JButton uploadBtn = new JButton("Upload File");
        uploadBtn.setBounds(150, 80, 180, 35);
        add(uploadBtn);

        JButton encryptBtn = new JButton("Encrypt File");
        encryptBtn.setBounds(150, 130, 180, 35);
        add(encryptBtn);

        JButton decryptBtn = new JButton("Decrypt File");
        decryptBtn.setBounds(150, 180, 180, 35);
        add(decryptBtn);

        // Upload Action
        uploadBtn.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int result = chooser.showOpenDialog(null);

            if(result == JFileChooser.APPROVE_OPTION) {

                selectedFile = chooser.getSelectedFile();

                JOptionPane.showMessageDialog(null,
                        "Selected File: " + selectedFile.getName());
            }
        });

        // Encrypt Action
        encryptBtn.addActionListener(e -> {

            try {

                if(selectedFile == null) {

                    JOptionPane.showMessageDialog(null,
                            "Please upload file first");

                    return;
                }

                String outputPath =
                        "encrypted_" + selectedFile.getName();

                EncryptionUtil.encryptFile(
                        selectedFile.getAbsolutePath(),
                        outputPath
                );

                JOptionPane.showMessageDialog(null,
                        "File Encrypted Successfully");

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(null,
                        "Encryption Failed");
            }
        });

        // Decrypt Action
        decryptBtn.addActionListener(e -> {

            try {

                if(selectedFile == null) {

                    JOptionPane.showMessageDialog(null,
                            "Please upload encrypted file first");

                    return;
                }

                String outputPath =
                        "decrypted_" + selectedFile.getName();

                EncryptionUtil.decryptFile(
                        selectedFile.getAbsolutePath(),
                        outputPath
                );

                JOptionPane.showMessageDialog(null,
                        "File Decrypted Successfully");

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(null,
                        "Decryption Failed");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {

        new Dashboard();
    }
}
