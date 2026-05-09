package repository;

import dto.EstudianteDTO;

import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {

    private final List<EstudianteDTO> estudiantes;

    public EstudianteRepository() {
        estudiantes = new ArrayList<>();
    }

    public void guardar(EstudianteDTO estudiante) {
        estudiantes.add(estudiante);
    }

    public List<EstudianteDTO> listar() {
        return estudiantes;
    }

    public boolean eliminar(String documento) {

        return estudiantes.removeIf(
                estudiante -> estudiante.getDocumento().equals(documento)
        );
    }

    public boolean existeDocumento(String documento) {

        for (EstudianteDTO estudiante : estudiantes) {

            if (estudiante.getDocumento().equals(documento)) {
                return true;
            }
        }

        return false;
    }
}