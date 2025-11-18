package vista;

import javax.swing.*;
import java.awt.Font;

public class PanelSelectorRegistro extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // Estos botones llevarán a los formularios específicos
    public JButton btnOpcionRegular;
    public JButton btnOpcionIntrusion;

    public PanelSelectorRegistro() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        JLabel titulo = ui.titulo("¿Qué tipo de evento desea registrar?");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBounds(100, 80, 600, 40);
        add(titulo);

        JLabel subtitulo = ui.label("Seleccione una opción para continuar:");
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        subtitulo.setBounds(100, 130, 600, 30);
        add(subtitulo);

        // Opción 1: Evento Regular
        btnOpcionRegular = ui.botonPrincipal("Evento Regular");
        btnOpcionRegular.setBounds(150, 250, 220, 80); // Botón grande
        btnOpcionRegular.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(btnOpcionRegular);

        // Opción 2: Intrusión
        btnOpcionIntrusion = ui.botonPrincipal("Evento de Intrusión");
        btnOpcionIntrusion.setBounds(430, 250, 220, 80); // Botón grande
        // Usamos un color distinto para diferenciarlo (ej. tono alerta)
        btnOpcionIntrusion.setBackground(new java.awt.Color(200, 80, 40));
        btnOpcionIntrusion.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(btnOpcionIntrusion);
    }
}