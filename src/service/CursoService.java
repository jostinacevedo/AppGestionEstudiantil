package service;

import dto.CursoDTO;
import repository.CursoRepository;

import java.util.List;

public class CursoService {

    private final CursoRepository repository;

    public CursoService() {
        repository = new CursoRepository();
    }

    public boolean registrar(CursoDTO curso) {

        if (curso.getCodigo().isEmpty()
                || curso.getNombre().isEmpty()) {
            return false;
        }

        repository.guardar(curso);
        return true;
    }

    public List<CursoDTO> listar() {
        return repository.listar();
    }
}