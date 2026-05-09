package dto;

public class CursoDTO {

    private final String codigo;
    private final String nombre;
    private final int intensidadHoraria;

    public CursoDTO(String codigo, String nombre, int intensidadHoraria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.intensidadHoraria = intensidadHoraria;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getIntensidadHoraria() {
        return intensidadHoraria;
    }
}