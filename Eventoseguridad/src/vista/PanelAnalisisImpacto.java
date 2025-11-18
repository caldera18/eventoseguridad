package vista;

import javax.swing.*;

public class PanelAnalisisImpacto extends JPanel {
    
    private LibreriaUI ui = new LibreriaUI();
    
    public JComboBox<String> cbIntrusiones;
    public JButton btnAnalizar;
    public JTextArea txtResultado;
    public JLabel lblNivelImpacto;

    public PanelAnalisisImpacto() {
        setLayout(null);
        setBackground(ui.panelIntermedio);
        
        JLabel titulo = ui.titulo("Analizar Impacto de Intrusión");
        titulo.setBounds(40, 20, 400, 40);
        add(titulo);
        
        JLabel lblSel = ui.label("Seleccione la Intrusión:");
        lblSel.setBounds(40, 80, 200, 30);
        add(lblSel);
        
        // Este combo se llenará desde la base de datos en el controlador
        cbIntrusiones = new JComboBox<>();
        cbIntrusiones.setBounds(220, 80, 250, 30);
        add(cbIntrusiones);
        
        btnAnalizar = ui.botonPrincipal("Calcular Impacto");
        btnAnalizar.setBounds(500, 80, 150, 30);
        add(btnAnalizar);
        
        // Área de resultados
        JLabel lblRes = ui.label("Resultado del Análisis:");
        lblRes.setBounds(40, 150, 200, 30);
        add(lblRes);
        
        txtResultado = ui.textArea();
        txtResultado.setText("Seleccione una intrusión para ver:\n- Datos afectados\n- Tiempo de exposición\n- Costo estimado");
        txtResultado.setEditable(false);
        
        JScrollPane scroll = new JScrollPane(txtResultado);
        scroll.setBounds(40, 190, 600, 200);
        add(scroll);
    }
}