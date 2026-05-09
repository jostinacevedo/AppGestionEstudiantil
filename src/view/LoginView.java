package view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtPassword;
    public JButton btnIngresar;

    public LoginView() {

        setTitle("Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(3, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        panel.add(new JLabel("Usuario:"));

        txtUsuario = new JTextField();

        panel.add(txtUsuario);

        panel.add(new JLabel("Contraseña:"));

        txtPassword = new JPasswordField();

        panel.add(txtPassword);

        btnIngresar = new JButton("Ingresar");

        panel.add(btnIngresar);

        add(panel);
    }
}