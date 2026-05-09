package controller;

import dto.EstudianteDTO;
import service.EstudianteService;
import utils.Mensajes;
import view.EstudianteView;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class EstudianteController {

    private final EstudianteView vista;
    private final EstudianteService service;

    public EstudianteController(EstudianteView vista) {

        this.vista = vista;
        this.service = new EstudianteService();

        iniciarEventos();
    }

    private void iniciarEventos() {

        vista.btnRegistrar.addActionListener(e -> registrar());

        vista.btnConsultar.addActionListener(e -> listar());

        vista.btnEliminar.addActionListener(e -> eliminar());
    }

    private void registrar() {

        String documento = vista.txtDocumento.getText();

        String nombre = vista.txtNombre.getText();

        String correo = vista.txtCorreo.getText();

        EstudianteDTO estudiante =
                new EstudianteDTO(
                        documento,
                        nombre,
                        correo
                );

        boolean registrado =
                service.registrar(estudiante);

        if (registrado) {

            Mensajes.informacion(
                    "Estudiante registrado correctamente"
            );

            limpiar();

            listar();

        } else {

            Mensajes.error(
                    "Datos inválidos o documento repetido"
            );
        }
    }

    private void listar() {

        DefaultTableModel modelo =
                (DefaultTableModel) vista.tabla.getModel();

        modelo.setRowCount(0);

        List<EstudianteDTO> estudiantes =
                service.listar();

        for (EstudianteDTO estudiante : estudiantes) {

            Object[] fila = {

                    estudiante.getDocumento(),
                    estudiante.getNombre(),
                    estudiante.getCorreo()
            };

            modelo.addRow(fila);
        }
    }

    private void eliminar() {

        String documento =
                vista.txtDocumento.getText();

        boolean eliminado =
                service.eliminar(documento);

        if (eliminado) {

            Mensajes.informacion(
                    "Estudiante eliminado correctamente"
            );

            limpiar();

            listar();

        } else {

            Mensajes.error(
                    "No existe un estudiante con ese documento"
            );
        }
    }

    private void limpiar() {

        vista.txtDocumento.setText("");

        vista.txtNombre.setText("");

        vista.txtCorreo.setText("");
    }
}