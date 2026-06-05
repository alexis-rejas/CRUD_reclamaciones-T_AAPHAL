package vallegrande.edu.pe.view;

import vallegrande.edu.pe.view.panels.ReclamacionPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal - CRUD Transaccional de Reclamaciones
 */
public class MainFrame extends JFrame {

    private ReclamacionPanel reclamacionPanel;

    public MainFrame() {
        setTitle("CRUD AAPHAL - Gestión de Reclamaciones (Transaccional)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        initComponents();
    }

    private void initComponents() {
        // Pestaña única de Reclamaciones
        reclamacionPanel = new ReclamacionPanel();
        add(reclamacionPanel, BorderLayout.CENTER);

        // Barra de estado
        JLabel statusBar = new JLabel("AAPHAL - CRUD Transaccional de Reclamaciones v1.0");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        statusBar.setFont(new Font("Arial", Font.PLAIN, 10));
        add(statusBar, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
