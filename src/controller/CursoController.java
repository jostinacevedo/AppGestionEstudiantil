package controller;

import dto.CursoDTO;
import service.CursoService;
import utils.Mensajes;
import view.CursoView;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class CursoController {

    private final CursoView vista;
    private final CursoService service;

    public CursoController(CursoView vista) {

        this.vista = vista;
        this.service = new CursoService();

        iniciarEventos();
    }

    private void iniciarEventos() {

        vista.btnRegistrar.addActionListener(e -> registrar());
        vista.btnConsultar.addActionListener(e -> listar());
    }

    private void registrar() {

        try {

            String codigo = vista.txtCodigo.getText();
            String nombre = vista.txtNombre.getText();

            int intensidad =
                    Integer.parseInt(vista.txtIntensidad.getText());

            CursoDTO curso =
                    new CursoDTO(codigo, nombre, intensidad);

            boolean registrado = service.registrar(curso);

            if (registrado) {

                Mensajes.informacion(
                        "Curso registrado correctamente"
                );

                limpiar();
                listar();

            } else {

                Mensajes.error(
                        "Datos inválidos"
                );
            }

        } catch (NumberFormatException e) {

            Mensajes.error(
                    "La intensidad horaria debe ser numérica"
            );
        }
    }

    private void listar() {

        DefaultTableModel modelo =
                (DefaultTableModel) vista.tabla.getModel();

        modelo.setRowCount(0);

        List<CursoDTO> cursos = service.listar();

        for (CursoDTO curso : cursos) {

            Object[] fila = {

                    curso.getCodigo(),
                    curso.getNombre(),
                    curso.getIntensidadHoraria()
            };

            modelo.addRow(fila);
        }
    }

    private void limpiar() {

        vista.txtCodigo.setText("");
        vista.txtNombre.setText("");
        vista.txtIntensidad.setText("");
    }
}