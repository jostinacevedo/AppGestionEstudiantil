package app;

import controller.LoginController;
import view.LoginView;

public class Main {

    public static void main(String[] args) {

        LoginView vistaLogin =
                new LoginView();

        new LoginController(vistaLogin);

        vistaLogin.setVisible(true);
    }
}