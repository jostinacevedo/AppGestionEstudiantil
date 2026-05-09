package dto;

public class EstudianteDTO {

    private final String documento;
    private final String nombre;
    private final String correo;

    public EstudianteDTO(String documento, String nombre, String correo) {
        this.documento = documento;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}