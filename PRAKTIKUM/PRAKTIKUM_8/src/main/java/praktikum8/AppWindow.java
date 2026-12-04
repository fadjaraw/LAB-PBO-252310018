package praktikum8;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import praktikum8.helper_classes.CustomFontLoader;
import praktikum8.helper_classes.OnClickEventHelper;
import praktikum8.helper_classes.OnFocusEventHelper;
import praktikum8.helper_classes.RoundedBorder;

public class AppWindow extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel panel;
    private JTextField usernameField;
    private JPasswordField passField;
    private JButton button;

    // Data login dari kode praktikum
    private String username = "admin";
    private String password = "anjay";

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AppWindow frame = new AppWindow();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public AppWindow() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(811, 438);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.decode("#1e1e1e"));
        setContentPane(panel);

        // Input Username
        usernameField = new JTextField("");
        usernameField.setBounds(58, 74, 150, 28);
        usernameField.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        usernameField.setBackground(Color.decode("#B2B2B2"));
        usernameField.setForeground(Color.decode("#656565"));
        usernameField.setBorder(new RoundedBorder(2, Color.decode("#979797"), 0));
        OnFocusEventHelper.setOnFocusText(usernameField, "Your Input!", Color.decode("#353535"), Color.decode("#656565"));
        panel.add(usernameField);

        // Input Password
        passField = new JPasswordField("");
        passField.setBounds(58, 114, 150, 28);
        passField.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        passField.setBackground(Color.decode("#B2B2B2"));
        passField.setForeground(Color.decode("#656565"));
        passField.setBorder(new RoundedBorder(2, Color.decode("#979797"), 0));
        OnFocusEventHelper.setOnFocusText(passField, "Your Password!", Color.decode("#353535"), Color.decode("#656565"));
        panel.add(passField);

        // Tombol Login
        button = new JButton("Click Me");
        button.setBounds(58, 158, 150, 32);
        button.setBackground(Color.decode("#2e2e2e"));
        button.setForeground(Color.decode("#D9D9D9"));
        button.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        button.setBorder(new RoundedBorder(4, Color.decode("#979797"), 1));
        button.setFocusPainted(false);
        OnClickEventHelper.setOnClickColor(button, Color.decode("#232323"), Color.decode("#2e2e2e"));

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                handleLogin();
            }
        });
        panel.add(button);
    }

    private void handleLogin() {
        String inputUsername = usernameField.getText();
        String inputPassword = new String(passField.getPassword());

        if (inputUsername.equals("Your Input!") || inputPassword.equals("Your Password!")) {
            JOptionPane.showMessageDialog(this, "Silakan isi username dan password!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (inputUsername.equals(username) && inputPassword.equals(password)) {
            JOptionPane.showMessageDialog(this, "Login Berhasil! Selamat datang, " + inputUsername, "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}