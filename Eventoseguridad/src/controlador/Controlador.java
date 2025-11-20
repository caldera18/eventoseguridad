package controlador;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Evento;
import modelo.Intrusion;
import vista.*;

public class Controlador {

    // MODELO: colecciones en memoria
    private ArrayList<Evento> listaEventos;
    private ArrayList<Intrusion> listaIntrusiones;

    // VISTA: ventana y paneles
    private Ventanaprincipal ventana;
    private PanelSelectorRegistro panelSelectorRegistro;
    private PanelRegistrarEvento panelRegistrarEvento;
    private PanelIntrusion panelIntrusion;
    private PanelListarEventos panelListarEventos;
    private PanelSelectorReporte panelSelectorReporte;
    private PanelAnalisisImpacto panelAnalisisImpacto;
    private PanelBloquearIP panelBloquearIP;
    private PanelMostrarInfo panelMostrarInfo;

    public Controlador(Ventanaprincipal ventana) {
        this.ventana = ventana;

        // Inicializar listas de memoria
        listaEventos = new ArrayList<>();
        listaIntrusiones = new ArrayList<>();

        // Crear paneles
        panelSelectorRegistro = new PanelSelectorRegistro();
        panelRegistrarEvento = new PanelRegistrarEvento();
        panelIntrusion = new PanelIntrusion();
        panelListarEventos = new PanelListarEventos();
        panelSelectorReporte = new PanelSelectorReporte();
        panelAnalisisImpacto = new PanelAnalisisImpacto();
        panelBloquearIP = new PanelBloquearIP();
        panelMostrarInfo = new PanelMostrarInfo();

        // Aquí vamos a conectar los botones
        configurarAccionesMenu();
        configurarAccionesRegistroEvento();
        configurarAccionesIntrusion();
        configurarAccionesListar();
        // Luego añadimos análisis y bloqueo
    }
    
    private void configurarAccionesMenu (){
        //registrar evento
        ventana.btnRegistrar.addActionListener(e-> {
        ventana.mostrarPanel(panelSelectorRegistro);
            });
        
        //Generar reportes
        ventana.btnReportes.addActionListener(e-> {
        ventana.mostrarPanel(panelSelectorReporte);
            });
        
        //Mostrar informacion
        ventana.btnInfo.addActionListener(e-> {
            cargarTabla(listaEventos);
            ventana.mostrarPanel(panelMostrarInfo);
        });
        
        //analizar impactop
        ventana.btnAnalizar.addActionListener(e-> {
        ventana.mostrarPanel(panelAnalisisImpacto);
            });
        
        //bloquear ip
        ventana.btnBloquear.addActionListener(e-> {
        ventana.mostrarPanel(panelBloquearIP);
            });
        
        ventana.btnSalir.addActionListener(e-> {
        System.exit(0);
            });
    }
    
    private void configurarAccionesRegistroEvento() {

    
        panelSelectorRegistro.btnOpcionRegular.addActionListener(e -> {
            ventana.mostrarPanel(panelRegistrarEvento);
        });

        
        panelSelectorRegistro.btnOpcionIntrusion.addActionListener(e -> {
            ventana.mostrarPanel(panelIntrusion);
        });

    
        panelRegistrarEvento.btnGuardar.addActionListener(e -> {
            registrarEventoRegular();
        });

        panelRegistrarEvento.btnLimpiar.addActionListener(e -> {
            limpiarFormularioEvento();
        });
    }

    private void registrarEventoRegular() {

        String id = panelRegistrarEvento.txtId.getText().trim();
        String amenaza = panelRegistrarEvento.txtAmenaza.getText().trim();
        String fecha = panelRegistrarEvento.txtFecha.getText().trim();
        String descripcion = panelRegistrarEvento.txtDescripcion.getText().trim();
        String riesgoTexto = (String) panelRegistrarEvento.cbRiesgo.getSelectedItem();

        // 1. Validaciones básicas
        if (id.isEmpty() || amenaza.isEmpty() || fecha.isEmpty() || descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Todos los campos son obligatorios.", 
                                        "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Parsear nivel de riesgo (ej: "1 - Bajo" → 1)
        int nivel = 0;
        try {
            nivel = Integer.parseInt(riesgoTexto.substring(0, 1));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(ventana, "Nivel de riesgo inválido.", 
                                        "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nivel < 1 || nivel > 3) {
            JOptionPane.showMessageDialog(ventana, "El nivel de riesgo debe ser 1, 2 o 3.", 
                                        "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Validar fecha (misma lógica que usabas en consola)
        if (!fechaValida(fecha)) {
            JOptionPane.showMessageDialog(ventana, "La fecha es inválida o futura. Use formato dd/MM/yyyy.", 
                                        "Error de fecha", JOptionPane.ERROR_MESSAGE);
            return;
        }

         // 4. Validar id (misma lógica que usabas en consola)
        if (existeId(id)) {
            JOptionPane.showMessageDialog(ventana, "El ID '" + id + "' ya existe. Por favor use otro.", 
                                        "Error de ID duplicado", JOptionPane.ERROR_MESSAGE);
            return; // Detenemos el guardado aquí
        }

        // 5. Si todo OK, creamos el objeto Evento
        Evento ev = new Evento(id, amenaza, nivel, fecha, descripcion);
        listaEventos.add(ev);

        JOptionPane.showMessageDialog(ventana, "Evento registrado correctamente.");

        limpiarFormularioEvento();
    }
    
    private boolean fechaValida(String fechaTexto) {
        try {
            java.time.format.DateTimeFormatter formato = 
                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            java.time.LocalDate fecha = java.time.LocalDate.parse(fechaTexto, formato);
            return !fecha.isAfter(java.time.LocalDate.now());
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }
    
    private void limpiarFormularioEvento() {
        panelRegistrarEvento.txtId.setText("");
        panelRegistrarEvento.txtAmenaza.setText("");
        panelRegistrarEvento.txtFecha.setText("");
        panelRegistrarEvento.txtDescripcion.setText("");
        panelRegistrarEvento.cbRiesgo.setSelectedIndex(0);
    }

    private void configurarAccionesIntrusion(){
        
    }
    
    private void configurarAccionesListar(){
        // Botón Filtrar
        panelMostrarInfo.btnFiltrar.addActionListener(e -> {
            filtrarEventos();
        });

        // Botón Mostrar Todo (resetea la tabla)
        panelMostrarInfo.btnMostrarTodo.addActionListener(e -> {
            panelMostrarInfo.txtBusqueda.setText("");
            cargarTabla(listaEventos);
        });
    }

    private void cargarTabla(ArrayList<Evento> listaParaMostrar) {
        // 1. Limpiar filas actuales
        panelMostrarInfo.modeloTabla.setRowCount(0);

        

        // 2. Recorrer la lista y agregar filas
        for (Evento ev : listaParaMostrar) {
            String textoRiesgo = "Desconocido";
            switch (ev.getNivelriesgo()) { //
                case 1: 
                    textoRiesgo = "Bajo"; 
                    break;
                case 2: 
                    textoRiesgo = "Medio"; 
                    break;
                case 3: 
                    textoRiesgo = "Alto"; 
                    break;
            }
            Object[] fila = {
                ev.getIdevento(),
                ev.getAmenaza(),
                textoRiesgo,
                ev.getFechadeteccion(),
                ev.getDescripcion()
            };
            panelMostrarInfo.modeloTabla.addRow(fila);
        }
    }

    // Lógica de filtrado
    private void filtrarEventos() {
        String textoBusqueda = panelMostrarInfo.txtBusqueda.getText().trim().toLowerCase();
        int opcionFiltro = panelMostrarInfo.cbTipoFiltro.getSelectedIndex();
        // Indices del ComboBox: 0 = ID, 1 = Riesgo, 2 = Fecha

        if (textoBusqueda.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Ingrese un valor para buscar.");
            return;
        }

        ArrayList<Evento> listaFiltrada = new ArrayList<>();

        for (Evento ev : listaEventos) {
            boolean coincide = false;

            switch (opcionFiltro) {
                case 0: // ID Evento
                    if (ev.getIdevento().toLowerCase().contains(textoBusqueda)) {
                        coincide = true;
                    }
                    break;
                case 1: // Nivel Riesgo
                    // El usuario ingresa "1", "2" o "3"
                    try {
                        int riesgoBusqueda = Integer.parseInt(textoBusqueda);
                        if (ev.getNivelriesgo() == riesgoBusqueda) {
                            coincide = true;
                        }
                    } catch (NumberFormatException ex) {
                        // Si no es número, ignoramos o podríamos avisar
                    }
                    break;
                case 2: // Fecha
                    if (ev.getFechadeteccion().equals(textoBusqueda)) { // Búsqueda exacta
                        coincide = true;
                    }
                    break;
            }

            if (coincide) {
                listaFiltrada.add(ev);
            }
        }

        // Actualizar la tabla con los resultados
        if (listaFiltrada.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "No se encontraron resultados.");
            cargarTabla(listaEventos); // Opcional: volver a mostrar todo o dejar tabla vacía
        } else {
            cargarTabla(listaFiltrada);
        }
    }
    
    //Validar id
    private boolean existeId(String idNuevo) {
    for (Evento ev : listaEventos) {
        // Comparamos los IDs (ignora mayúsculas/minúsculas si quieres)
        if (ev.getIdevento().equalsIgnoreCase(idNuevo)) {
            return true; // Ya existe
        }
    }
    return false; // No existe
}
    
    
    
}
