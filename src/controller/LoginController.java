package controller;

import service.LoginService;
import utils.Mensajes;
import view.LoginView;
import view.MenuView;

public class LoginController {

    private final LoginView vista;
    private final LoginService service;

    public LoginController(LoginView vista) {

        this.vista = vista;
        this.service = new LoginService();

        iniciarEventos();
    }

    private void iniciarEventos() {

        vista.btnIngresar.addActionListener(e -> login());
    }

    private void login() {

        String usuario = vista.txtUsuario.getText();
        String password = String.valueOf(vista.txtPassword.getPassword());

        boolean acceso = service.validar(usuario, password);

        if (acceso) {

            Mensajes.informacion("Bienvenido al sistema");

            MenuView menu = new MenuView();
            menu.setVisible(true);

            vista.dispose();

        } else {
            Mensajes.error("Credenciales incorrectas");
        }
    }
}