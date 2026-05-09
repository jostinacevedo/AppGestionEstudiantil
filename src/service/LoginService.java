package service;

import repository.UsuarioRepository;

public class LoginService {

    private final UsuarioRepository repository;

    public LoginService() {
        repository = new UsuarioRepository();
    }

    public boolean validar(String usuario, String password) {
        return repository.validarCredenciales(usuario, password);
    }
}