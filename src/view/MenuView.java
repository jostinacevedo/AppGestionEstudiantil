package view;

import controller.CursoController;
import controller.EstudianteController;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {

    public MenuView() {

        setTitle("Menú Principal");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btnEstudiantes =
                new JButton("Gestión Estudiantes");

        JButton btnCursos =
                new JButton("Gestión Cursos");

        btnEstudiantes.addActionListener(e -> {

            EstudianteView vista =
                    new EstudianteView();

            new EstudianteController(vista);

            vista.setVisible(true);
        });

        btnCursos.addActionListener(e -> {

            CursoView vista =
                    new CursoView();

            new CursoController(vista);

            vista.setVisible(true);
        });

        JPanel panel =
                new JPanel(new GridLayout(2, 1, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        panel.add(btnEstudiantes);
        panel.add(btnCursos);

        add(panel);
    }
}