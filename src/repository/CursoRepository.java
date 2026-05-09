package repository;

import dto.CursoDTO;

import java.util.ArrayList;
import java.util.List;

public class CursoRepository {

    private final List<CursoDTO> cursos;

    public CursoRepository() {
        cursos = new ArrayList<>();
    }

    public void guardar(CursoDTO curso) {
        cursos.add(curso);
    }

    public List<CursoDTO> listar() {
        return cursos;
    }
}