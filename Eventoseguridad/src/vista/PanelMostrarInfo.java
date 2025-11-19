package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;

public class PanelMostrarInfo extends JPanel {

    private LibreriaUI ui = new LibreriaUI();

    // --- COMPONENTES PÚBLICOS (Para el Controlador) ---
    
    // Tabla y Modelo
    public DefaultTableModel modeloTabla;
    public JTable tablaEventos;
    
    // Filtros
    public JComboBox<String> cbTipoFiltro;
    public JTextField txtBusqueda;
    public JButton btnFiltrar;
    public JButton btnMostrarTodo;

    public PanelMostrarInfo() {
        setLayout(null);
        setBackground(ui.panelIntermedio);

        // Título
        JLabel titulo = ui.titulo("Listado de Eventos");
        titulo.setBounds(40, 20, 400, 40);
        add(titulo);

        // --- SECCIÓN DE FILTROS ---
        
        JLabel lblFiltro = ui.label("Filtrar por:");
        lblFiltro.setBounds(40, 70, 80, 30);
        add(lblFiltro);

        // Opciones de filtrado
        String[] opciones = {"ID Evento", "Nivel Riesgo (1-3)", "Fecha (dd/MM/yyyy)"};
        cbTipoFiltro = new JComboBox<>(opciones);
        cbTipoFiltro.setBounds(120, 70, 150, 30);
        add(cbTipoFiltro);

        // Campo de texto para buscar
        txtBusqueda = ui.textField(150, 30);
        txtBusqueda.setBounds(280, 70, 150, 30);
        add(txtBusqueda);

        // Botón buscar
        btnFiltrar = ui.boton("Buscar");
        btnFiltrar.setBounds(440, 70, 100, 30);
        add(btnFiltrar);

        // Botón limpiar filtro
        btnMostrarTodo = ui.boton("Ver Todos");
        btnMostrarTodo.setBounds(550, 70, 100, 30);
        add(btnMostrarTodo);

        // --- TABLA ---

        // 1. Definir columnas
        String[] columnas = {"ID", "Amenaza", "Riesgo", "Fecha", "Descripción"};
        
        // 2. Inicializar modelo no editable
        modeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacemos que la tabla no sea editable
            }
        };

        // 3. Crear tabla
        tablaEventos = new JTable(modeloTabla);
        tablaEventos.setRowHeight(25);
        
        // 4. Meter tabla en ScrollPane (necesario para ver los encabezados)
        JScrollPane scroll = new JScrollPane(tablaEventos);
        scroll.setBounds(40, 120, 610, 300); // Ajusta el tamaño según tu ventana
        add(scroll);
    }
}