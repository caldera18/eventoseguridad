package vista;

import javax.swing.*;
import java.awt.Color;

public class PanelSelectorReporte extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // Componentes públicos para el controlador
    public JComboBox<String> cbTipoReporte; // Básico o Intrusión
    public JRadioButton rbBasico;
    public JRadioButton rbDetallado;
    public ButtonGroup grupoNivel; // Para agrupar los radio buttons
    public JButton btnGenerarPDF;
    public JButton btnVistaPrevia;

    public PanelSelectorReporte() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        JLabel titulo = ui.titulo("Generación de Reportes");
        titulo.setBounds(40, 30, 400, 40);
        add(titulo);

        // --- PASO 1: TIPO DE REPORTE ---
        JLabel lblTipo = ui.label("1. Seleccione el Tipo de Reporte:");
        lblTipo.setBounds(40, 100, 300, 30);
        add(lblTipo);

        cbTipoReporte = new JComboBox<>(new String[]{"Reporte General (Eventos)", "Reporte de Intrusiones"});
        cbTipoReporte.setBounds(40, 140, 300, 35);
        cbTipoReporte.setFont(ui.fuenteNormal);
        add(cbTipoReporte);

        // --- PASO 2: NIVEL DE DETALLE (Tu segunda llave) ---
        JLabel lblNivel = ui.label("2. Seleccione Nivel de Detalle:");
        lblNivel.setBounds(40, 210, 300, 30);
        add(lblNivel);

        rbBasico = new JRadioButton("Reporte Básico");
        rbBasico.setBounds(40, 250, 150, 30);
        rbBasico.setBackground(ui.panelIntermedio);
        rbBasico.setForeground(Color.WHITE);
        rbBasico.setFont(ui.fuenteNormal);
        rbBasico.setSelected(true); // Por defecto

        rbDetallado = new JRadioButton("Reporte Detallado");
        rbDetallado.setBounds(200, 250, 200, 30);
        rbDetallado.setBackground(ui.panelIntermedio);
        rbDetallado.setForeground(Color.WHITE);
        rbDetallado.setFont(ui.fuenteNormal);

        // Agrupamos para que solo se pueda elegir uno
        grupoNivel = new ButtonGroup();
        grupoNivel.add(rbBasico);
        grupoNivel.add(rbDetallado);

        add(rbBasico);
        add(rbDetallado);

        // --- BOTONES DE ACCIÓN ---
        btnVistaPrevia = ui.boton("Vista Previa en Pantalla");
        btnVistaPrevia.setBounds(40, 350, 200, 45);
        add(btnVistaPrevia);
        
        btnGenerarPDF = ui.botonPrincipal("Descargar / Exportar");
        btnGenerarPDF.setBounds(260, 350, 200, 45);
        add(btnGenerarPDF);
    }
}