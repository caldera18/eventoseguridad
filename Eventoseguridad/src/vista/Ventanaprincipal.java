package vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.*;

public class Ventanaprincipal extends JFrame {

    private JPanel panelMenu;
    private JPanel panelContenido;
    private LibreriaUI ui = new LibreriaUI();

    // --- LOS 5 BOTONES NUEVOS ---
    public JButton btnRegistrar; // Abre selector (Regular vs Intrusión)
    public JButton btnReportes;  // Abre selector (Básico vs Detallado...)
    public JButton btnInfo;      // Mostrar información básica
    public JButton btnAnalizar;  // Analizar impacto
    public JButton btnBloquear;  // Bloquear IP
    
    // Botón extra siempre útil
    public JButton btnSalir;

    public Ventanaprincipal() {
        setTitle("Sistema de Seguridad - Flujo Definido");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        crearMenuLateral();
        crearPanelContenido();
        
        // Panel inicial de bienvenida
        mostrarPanel(panelBienvenida());
        setVisible(true);
    }

    private void crearMenuLateral() {
        panelMenu = new JPanel();
        panelMenu.setPreferredSize(new Dimension(220, 700));
        panelMenu.setBackground(ui.fondoOscuro);
        panelMenu.setLayout(null);

        // Definimos los textos según tu diagrama
        btnRegistrar = ui.boton("Registrar Evento");
        btnReportes = ui.boton("Generar Reportes");
        btnInfo = ui.boton("Mostrar Información");
        btnAnalizar = ui.boton("Analizar Impacto");
        btnBloquear = ui.boton("Bloquear IP");
        btnSalir = ui.boton("Salir del Sistema");

        JButton[] botones = {btnRegistrar, btnReportes, btnInfo, btnAnalizar, btnBloquear, btnSalir};

        int y = 50;
        for (JButton b : botones) {
            b.setBounds(20, y, 180, 45); // Botones un poco más grandes
            panelMenu.add(b);
            y += 65; // Más espacio entre botones
        }

        add(panelMenu, BorderLayout.WEST);
    }

    private void crearPanelContenido() {
        panelContenido = new JPanel();
        panelContenido.setLayout(new BorderLayout());
        add(panelContenido, BorderLayout.CENTER);
    }

    public void mostrarPanel(JPanel panel) {
        panelContenido.removeAll();
        panelContenido.add(panel, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }
    
    // Panel placeholder para el inicio
    public JPanel panelBienvenida() {
        JPanel panel = ui.panel(800, 600);
        JLabel titulo = ui.titulo("Bienvenido al Sistema");
        titulo.setBounds(50, 50, 400, 30);
        panel.add(titulo);
        return panel;
    }
}