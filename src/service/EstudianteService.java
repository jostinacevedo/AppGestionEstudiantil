package service;

import dto.EstudianteDTO;
import repository.EstudianteRepository;

import java.util.List;

public class EstudianteService {

    private final EstudianteRepository repository;

    public EstudianteService() {
        repository = new EstudianteRepository();
    }

    public boolean registrar(EstudianteDTO estudiante) {

        if (estudiante.getDocumento().isEmpty()
                || estudiante.getNombre().isEmpty()
                || estudiante.getCorreo().isEmpty()) {
            return false;
        }

        if (repository.existeDocumento(estudiante.getDocumento())) {
            return false;
        }

        repository.guardar(estudiante);
        return true;
    }

    public List<EstudianteDTO> listar() {
        return repository.listar();
    }

    public boolean eliminar(String documento) {
        return repository.eliminar(documento);
    }
}