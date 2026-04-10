package controlador;

import modelo.TareaModel;
import vista.VentanaPrincipalView;

import javax.swing.*;
import java.util.ArrayList;

public class TareaController {
    private VentanaPrincipalView vista;
    private ArrayList<TareaModel> tareas;

    public TareaController(VentanaPrincipalView vista) {
        this.vista = vista;
        this.tareas = new ArrayList<>();

        initEventos();
    }

    private void initEventos() {
        vista.btnAgregar.addActionListener(e -> agregarTarea());
        vista.btnCompletar.addActionListener(e -> completarTarea());
        vista.btnEliminar.addActionListener(e -> eliminarTarea());
    }

    private void agregarTarea() {
        String nombre = vista.txtTarea.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No puedes agregar tareas vacías");
            return;
        }

        tareas.add(new TareaModel(nombre));
        actualizarTabla();
        vista.txtTarea.setText("");
    }

    private void completarTarea() {
        int fila = vista.tabla.getSelectedRow();
        if (fila >= 0) {
            tareas.get(fila).setCompletada(true);
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(vista, "Selecciona una tarea para completar");
        }
    }

    private void eliminarTarea() {
        int fila = vista.tabla.getSelectedRow();
        if (fila >= 0) {
            tareas.remove(fila);
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(vista, "Selecciona una tarea para eliminar");
        }
    }

    private void actualizarTabla() {
        vista.modeloTabla.setRowCount(0);
        for (TareaModel t : tareas) {
            String estado = t.isCompletada() ? "Completada" : "Pendiente";
            vista.modeloTabla.addRow(new Object[]{t.getNombre(), estado});
        }
    }
}