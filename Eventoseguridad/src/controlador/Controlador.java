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
    private ArrayList<Bloqueo> listaBloqueos;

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
        listaBloqueos = new ArrayList<>();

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
        configurarAccionesBloqueo();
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

    private void configurarAccionesBloqueo() {
        
        // 1. ACCIÓN BLOQUEAR
        panelBloquearIP.btnBloquear.addActionListener(e -> {
            String ip = panelBloquearIP.txtIP.getText().trim();
            String motivo = panelBloquearIP.txtMotivo.getText().trim();
            
            // A. Validar campos vacíos
            if (ip.isEmpty() || motivo.isEmpty()) {
                JOptionPane.showMessageDialog(ventana, "Debe ingresar IP y Motivo.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // B. [NUEVO] Validar Formato de IP (x.x.x.x)
            if (!esIpValida(ip)) {
                JOptionPane.showMessageDialog(ventana, 
                    "El formato de la IP es incorrecto.\nDebe ser tipo: 192.168.1.5 (Números del 0 al 255)", 
                    "Error de Formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // C. [NUEVO] Validar si ya existe (Duplicados)
            if (existeIPBloqueada(ip)) {
                JOptionPane.showMessageDialog(ventana, "Esta IP ya se encuentra bloqueada.", "Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // D. Guardar y Mostrar (Si pasa todas las validaciones)
            String fecha = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            
            // Guardar en memoria
            Bloqueo nuevoBloqueo = new Bloqueo(ip, fecha, motivo);
            listaBloqueos.add(nuevoBloqueo);
            
            // Agregar a la tabla visualmente
            Object[] fila = {ip, fecha, motivo};
            panelBloquearIP.modeloBloqueos.addRow(fila);
            
            JOptionPane.showMessageDialog(ventana, "IP Bloqueada exitosamente.");
            
            // Limpiar campos
            panelBloquearIP.txtIP.setText("");
            panelBloquearIP.txtMotivo.setText("");
        });

        // 2. ACCIÓN LIBERAR (Igual que antes)
        panelBloquearIP.btnLiberar.addActionListener(e -> {
            int filaSeleccionada = panelBloquearIP.tablaBloqueos.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(ventana, "Seleccione una IP de la tabla para liberar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(ventana, "¿Seguro que desea liberar esta IP?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                listaBloqueos.remove(filaSeleccionada);
                panelBloquearIP.modeloBloqueos.removeRow(filaSeleccionada);
                JOptionPane.showMessageDialog(ventana, "IP Liberada.");
            }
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
    
    //Agregar Bloqueo
    private class Bloqueo {
        String ip;
        String fecha;
        String motivo;

        public Bloqueo(String ip, String fecha, String motivo) {
            this.ip = ip;
            this.fecha = fecha;
            this.motivo = motivo;
        }
    }

    //Valida si existe la ip
    private boolean existeIPBloqueada(String ipNueva) {
        for (Bloqueo b : listaBloqueos) {
            if (b.ip.equals(ipNueva)) {
                return true; // Encontró una igual
            }
        }
        return false; // No encontró nada
    }

    // valida el formato de la ip tiene que ser 0.0.0.0 desde el 0 hasta el 255 en cada octeto
    private boolean esIpValida(String ip) {
        // Esta expresión regular verifica 4 bloques de números separados por puntos
        // y asegura que cada número esté entre 0 y 255.
        String PATRON_IP = 
            "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";
            
        return ip.matches(PATRON_IP);
    }
    
}
