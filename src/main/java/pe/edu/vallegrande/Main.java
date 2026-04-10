import controlador.TareaController;
import vista.VentanaPrincipalView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        VentanaPrincipalView vista = new VentanaPrincipalView();
        new TareaController(vista);
        vista.setVisible(true);
    }
}