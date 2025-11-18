package vista;

import java.awt.Color;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelListarEventos extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // PÚBLICOS PARA EL CONTROLADOR
    public JTable tablaEventos;
    public DefaultTableModel modeloTabla;
    public JButton btnRefrescar;

    public PanelListarEventos() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        JLabel titulo = ui.titulo("Información Básica de Eventos");
        titulo.setBounds(40, 20, 400, 40);
        add(titulo);

        // Botón Refrescar
        btnRefrescar = ui.boton("Actualizar Tabla");
        btnRefrescar.setBounds(550, 25, 150, 35);
        add(btnRefrescar);

        // --- CONFIGURACIÓN TABLA ---
        String[] columnas = {"ID", "Tipo", "Riesgo", "Fecha", "Descripción/Detalle"};
        
        // Modelo no editable
        modeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEventos = new JTable(modeloTabla);
        
        // Estilos visuales (manteniendo tu diseño dark)
        tablaEventos.setFont(ui.fuenteNormal);
        tablaEventos.setRowHeight(30);
        tablaEventos.setBackground(Color.WHITE);
        tablaEventos.setForeground(Color.BLACK);
        
        // Estilo encabezado
        JTableHeader th = tablaEventos.getTableHeader();
        th.setBackground(ui.botonPrincipal);
        th.setForeground(Color.WHITE);
        th.setFont(ui.fuenteNormal);

        // Centrar datos
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        tablaEventos.setDefaultRenderer(Object.class, center);

        JScrollPane scroll = new JScrollPane(tablaEventos);
        scroll.setBounds(40, 80, 660, 400);
        add(scroll);
    }
}