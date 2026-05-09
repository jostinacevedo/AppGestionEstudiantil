package repository;

import dto.UsuarioDTO;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private final List<UsuarioDTO> usuarios;

    public UsuarioRepository() {

        usuarios = new ArrayList<>();

        usuarios.add(new UsuarioDTO("admin", "123"));
    }

    public boolean validarCredenciales(String usuario, String password) {

        for (UsuarioDTO u : usuarios) {

            if (u.getUsuario().equals(usuario)
                    && u.getPassword().equals(password)) {
                return true;
            }
        }

        return false;
    }
}