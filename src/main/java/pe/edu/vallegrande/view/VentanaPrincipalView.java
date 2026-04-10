package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPrincipalView extends JFrame {

    public JTextField txtTarea;
    public JButton btnAgregar, btnEliminar, btnCompletar;
    public JTable tabla;
    public DefaultTableModel modeloTabla;

    public VentanaPrincipalView() {
        setTitle("Gestor de Tareas");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // PANEL SUPERIOR: "Mis Tareas"
        JPanel panelTop = new JPanel(new BorderLayout(5, 5));
        JLabel lblTitulo = new JLabel("Mis Tareas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        txtTarea = new JTextField();
        btnAgregar = new JButton("Agregar");
        btnAgregar.setBackground(new Color(102, 102, 255)); // violeta
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setOpaque(true);
        btnAgregar.setBorderPainted(false);

        JPanel panelInput = new JPanel(new BorderLayout(5, 5));
        panelInput.add(txtTarea, BorderLayout.CENTER);
        panelInput.add(btnAgregar, BorderLayout.EAST);

        panelTop.add(lblTitulo, BorderLayout.NORTH);
        panelTop.add(panelInput, BorderLayout.CENTER);
        panelTop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // TABLA
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("Tarea");
        modeloTabla.addColumn("Estado");

        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tabla);

        // PANEL INFERIOR: botones
        JPanel panelBotones = new JPanel();
        btnCompletar = new JButton("Completar");
        btnCompletar.setBackground(new Color(0, 204, 0)); // verde
        btnCompletar.setForeground(Color.WHITE);
        btnCompletar.setOpaque(true);
        btnCompletar.setBorderPainted(false);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(255, 51, 51)); // rojo
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setOpaque(true);
        btnEliminar.setBorderPainted(false);

        panelBotones.add(btnCompletar);
        panelBotones.add(btnEliminar);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // AGREGAR COMPONENTES
        add(panelTop, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}