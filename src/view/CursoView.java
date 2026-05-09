package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CursoView extends JFrame {

    public JTextField txtCodigo;
    public JTextField txtNombre;
    public JTextField txtIntensidad;

    public JButton btnRegistrar;
    public JButton btnConsultar;

    public JTable tabla;

    public CursoView() {

        setTitle("Gestión Cursos");

        setSize(700, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = new JPanel();

        panelFormulario.setLayout(
                new GridLayout(3, 2, 10, 10)
        );

        panelFormulario.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        10,
                        20
                )
        );

        panelFormulario.add(new JLabel("Código:"));

        txtCodigo = new JTextField();

        panelFormulario.add(txtCodigo);

        panelFormulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();

        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Intensidad Horaria:"));

        txtIntensidad = new JTextField();

        panelFormulario.add(txtIntensidad);

        JPanel panelBotones = new JPanel();

        btnRegistrar = new JButton("Registrar");

        btnConsultar = new JButton("Consultar");

        panelBotones.add(btnRegistrar);

        panelBotones.add(btnConsultar);

        DefaultTableModel modelo =
                new DefaultTableModel();

        modelo.addColumn("Código");

        modelo.addColumn("Nombre");

        modelo.addColumn("Intensidad Horaria");

        tabla = new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        JPanel panelSuperior = new JPanel();

        panelSuperior.setLayout(
                new BorderLayout()
        );

        panelSuperior.add(
                panelFormulario,
                BorderLayout.CENTER
        );

        panelSuperior.add(
                panelBotones,
                BorderLayout.SOUTH
        );

        add(panelSuperior, BorderLayout.NORTH);

        add(scroll, BorderLayout.CENTER);
    }
}