package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EstudianteView extends JFrame {

    public JTextField txtDocumento;
    public JTextField txtNombre;
    public JTextField txtCorreo;

    public JButton btnRegistrar;
    public JButton btnConsultar;
    public JButton btnEliminar;

    public JTable tabla;

    public EstudianteView() {

        setTitle("Gestión Estudiantes");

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

        panelFormulario.add(new JLabel("Documento:"));

        txtDocumento = new JTextField();

        panelFormulario.add(txtDocumento);

        panelFormulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();

        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Correo:"));

        txtCorreo = new JTextField();

        panelFormulario.add(txtCorreo);

        JPanel panelBotones = new JPanel();

        btnRegistrar = new JButton("Registrar");

        btnConsultar = new JButton("Consultar");

        btnEliminar = new JButton("Eliminar");

        panelBotones.add(btnRegistrar);

        panelBotones.add(btnConsultar);

        panelBotones.add(btnEliminar);

        DefaultTableModel modelo =
                new DefaultTableModel();

        modelo.addColumn("Documento");

        modelo.addColumn("Nombre");

        modelo.addColumn("Correo");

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