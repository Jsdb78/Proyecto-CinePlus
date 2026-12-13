/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;
import Modelo.*; // se utiliza el * para importar todas las clases y las interfaces publicas en el paquete
import java.util.ArrayList;

/**
 *
 * @author PC
 */

// Ventana principal de CinePlus donde se eligen funciones, asientos, combos y se arma el resumen de la venta

public class VentanaCinePlus extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaCinePlus.class.getName());
    
    //Estado actual de la compra: sala activa, sillas elegidas, boletos, función y combos base
    private Sala salaActual;
    private ArrayList<String> sillasSeleccionadas = new ArrayList<String>();
    private int  cantidadBoletos = 1;
    private FuncionCine funcionActual;
    private ComboPalomitas comboPalomitasBase = new ComboPalomitas("Combo Palomitas (Grande)", 100.0);
    private ComboHotdog comboHotdogBase = new ComboHotdog("Combo Hotdog + Bebida", 110.0);
    
    //Prepara la ventana, centra la pantalla y deja listas funciones, horarios y combos
    public VentanaCinePlus() {
        initComponents();
        setLocationRelativeTo(null);

        inicializarFunciones();
        cargarHorariosDisponibles();
        
        configurarEventosCombos();
        reiniciarCombos();
    }
    
    //Agrupa una función con su sala correspondiente para enlazarlos facilmente
    private static class DetalleFuncion{
        FuncionCine funcion;
        Sala sala;

        //Guarda la funcion y la sala asignada a ella
        public DetalleFuncion(FuncionCine funcion, Sala sala) {
            this.funcion = funcion;
            this.sala = sala;
        }
        
    }
    
    //Catalogo general de funciones disponibles y bandera para evitar disparos repetidos al llenar horarios
    private ArrayList<DetalleFuncion> catalogoFunciones = new ArrayList<DetalleFuncion>();
    private boolean actualizandoHorarios = false;
    
    //Crea las salas normales y VIP y carga todas las funciones disponibles en el catalogo
    private void inicializarFunciones(){
        catalogoFunciones.clear();
        
        //Salas Normales de 4 Filas * 6 Columnas
        Sala sala1 = new Sala(1,4,6);
        Sala sala2 = new Sala(2,4,6);
        Sala sala3 = new Sala(3,4,6);
        Sala sala4 = new Sala(4,4,6);
        
        //Salas VIP de 2 Filas * 4 Columnas
        Sala sala5 = new Sala(5,2,4);
        Sala sala6 = new Sala(6,2,4);
        
        //SALAS #1 al #6 (Normal)
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Avengers Doomsday", "10:30 AM", "Doblada al español", 120.0), new Sala(1,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Avengers Doomsday", "2:30 PM", "Original c/subtitulos", 120.0), new Sala(1,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Toy Story 5", "5:00 PM", "Original c/subtitulos", 120.0), new Sala(1,4,6)));
        
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Dune: Messiah", "12:00 PM", "Original c/subtitulos", 120.0), new Sala(2,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Dune: Messiah", "5:00 PM", "Doblada al español", 120.0), new Sala(2,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("La galerista", "8:15 PM", "Doblada al español", 120.0), new Sala(2,4,6)));
        
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("La galerista", "10:30 AM", "Doblada al español", 120.0), new Sala(3,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("La galerista", "2:30 PM", "Original c/subtitulos", 120.0), new Sala(3,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Avengers Doomsday", "8:15 PM", "Doblada al español", 120.0), new Sala(3,4,6)));
        
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Toy Story 5", "12:00 PM", "Doblada al español", 120.0), new Sala(4,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Toy Story 5", "2:30 PM", "Original c/subtitulos", 120.0), new Sala(4,4,6)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionNormal("Dune: Messiah", "8:15 PM", "Original c/subtitulos", 120.0), new Sala(4,4,6)));

        //SALAS #5 Y #6 (VIP)
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("Avengers Doomsday", "5:00 PM", "Original c/subtitulos", 170.0), new Sala(5,2,4)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("Avengers Doomsday", "8:15 PM", "Doblada al español", 170.0), new Sala(5,2,4)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("Dune: Messiah", "2:30 PM", "Original c/subtitulos", 170.0), new Sala(5,2,4)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("Dune: Messiah", "10:30 PM", "Doblada al español", 170.0), new Sala(5,2,4)));
        
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("La galerista", "5:00 PM", "Original c/subtitulos", 170.0), new Sala(6,2,4)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("La galerista", "8:15 PM", "Doblada al español", 170.0), new Sala(6,2,4)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("Toy Story 5", "2:30 PM", "Doblada al español", 170.0), new Sala(6,2,4)));
        catalogoFunciones.add(new DetalleFuncion(
            new FuncionVIP("Toy Story 5", "10:30 PM", "Original c/subtitulos", 170.0), new Sala(6,2,4)));
    }
      
    // Valida la pelicula seleccionada del usuario
    private String obtenerPeliculaSeleccionada(){
        if (rdoPelicula2.isSelected()){
            return "Dune: Messiah";
        }
        if (rdoPelicula3.isSelected()){
            return "La galerista";
        }
        if (rdoPelicula4.isSelected()){
            return "Toy Story 5";
        }
        return "Avengers Doomsday";
    }    
    
    // Valida el idioma seleccionado por el usuario
    private String obtenerIdiomaSeleccionado(){
        if (rdoSubtitulada.isSelected()){
            return "Original c/subtitulos";
        }
        return "Doblada al español";
    }
    
    // Valida el tipo de sala seleccionado por el usuario
    private String obtenerTipoSalaSeleccionada(){
        if (rdoVIP.isSelected()){
            return "Sala VIP";
        }
        return "Sala Normal";
    }
    
    //Configuracion de Horarios dinamico segun lo que el usuario selecciona
    private void cargarHorariosDisponibles() {
    actualizandoHorarios = true;
    cmbHorario.removeAllItems();

    String peli = obtenerPeliculaSeleccionada();
    String idioma = obtenerIdiomaSeleccionado();
    String tipo = obtenerTipoSalaSeleccionada();

    //Busca en el catalogo las funciones que coinciden con la selección actual
    for (int i = 0; i < catalogoFunciones.size(); i++) {
        DetalleFuncion df = catalogoFunciones.get(i);
        FuncionCine f = df.funcion;

        if (f.getPelicula().equals(peli)
                && f.getIdioma().equals(idioma)
                && f.getTipoSalon().equals(tipo)) {
            cmbHorario.addItem(f.getHorario());
        }
    }

        actualizandoHorarios = false;
        sincronizarFuncionDesdeHorario();
    }

    //Actualiza la funcion y sala activa segun el horario elegido, refresca textos y redibuja el mapa
    private void sincronizarFuncionDesdeHorario() {
        if (actualizandoHorarios) {
            return;
    }

    String peli = obtenerPeliculaSeleccionada();
    String idioma = obtenerIdiomaSeleccionado();
    String tipo = obtenerTipoSalaSeleccionada();
    Object itemHorario = cmbHorario.getSelectedItem();

    funcionActual = null;
    salaActual = null;

    //Ubica el detalle exacto de funcion y sala para el horario seleccionado
    if (itemHorario != null) {
        String horario = itemHorario.toString();

        for (int i = 0; i < catalogoFunciones.size(); i++) {
            DetalleFuncion df = catalogoFunciones.get(i);
            FuncionCine f = df.funcion;

            if (f.getPelicula().equals(peli)
                    && f.getIdioma().equals(idioma)
                    && f.getTipoSalon().equals(tipo)
                    && f.getHorario().equals(horario)) {
                funcionActual = f;
                salaActual = df.sala;
                break;
            }
        }
    }

    //Muestra la sala y precio del boleto si hay funcion valida, o avisa que no hay funcion
    if (funcionActual != null && salaActual != null) {
        String etiquetaTipo = rdoVIP.isSelected() ? "VIP" : "Normal";
        lblSalavalor.setText("Sala# " + salaActual.getNumeroSala() + " (" + etiquetaTipo + ")");
        lblPrecioValor.setText("Precio Boleto: L. " + String.format("%.2f", funcionActual.calcularPrecioBoleto()));
    } else {
        lblSalavalor.setText("Sin función");
        lblPrecioValor.setText("Precio Boleto: L. 0.00");
    }

    //Limpia sillas previas al cambiar de funcion y actualiza el mapa y el total
        sillasSeleccionadas.clear();
        dibujarMapaSillas();
        actualizarTotalActual();
    }
    
    //Revisa los cambios en las cantidades de combos para recalcular el total al instante
    private void configurarEventosCombos() {
        spnPalomitas.addChangeListener(new javax.swing.event.ChangeListener() {
            //Se dispara cada vez que cambia la cantidad de palomitas
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                actualizarTotalActual();
            }
        });

        spnHotdog.addChangeListener(new javax.swing.event.ChangeListener() {
            //Se dispara cada vez que cambia la cantidad de hotdogs
            @Override
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                actualizarTotalActual();
            }
        });
    }

    //Suma el valor de los boletos mas los combos marcados y muestra el total en pantalla
    private void actualizarTotalActual() {
        
        double total = 0;

        //Suma el valor de los boletos de la funcion actual
        if (funcionActual != null) {
            total = total + (funcionActual.calcularPrecioBoleto() * cantidadBoletos);
        }

        //Suma el combo de palomitas si esta marcado
        if (chkPalomitas.isSelected()) {
            int cantPal = (Integer) spnPalomitas.getValue();
            total = total + (comboPalomitasBase.calcularPrecioCombo() * cantPal);
        }

        //Suma el combo de hotdog si esta marcado
        if (chkHotdog.isSelected()) {
            int cantHot = (Integer) spnHotdog.getValue();
            total = total + (comboHotdogBase.calcularPrecioCombo() * cantHot);
        }

        lblTotalActual.setText("L. " + String.format("%.2f", total));
    }

    //Desmarca los combos, pone sus cantidades en cero y bloquea sus contadores
    private void reiniciarCombos() {
        chkPalomitas.setSelected(false);
        spnPalomitas.setValue(0);
        spnPalomitas.setEnabled(false);

        chkHotdog.setSelected(false);
        spnHotdog.setValue(0);
        spnHotdog.setEnabled(false);
    }
    
    //Generar mapas de las salas dinamicas segun lo que se va seleccionando
    private void dibujarMapaSillas(){
        pnlMapa.removeAll();
        
        //Si no hay sala activa, muestra un aviso y detiene el dibujo
        if (salaActual == null){
            pnlMapa.setLayout(new java.awt.FlowLayout());
            pnlMapa.add(new javax.swing.JLabel("Seleccione una funcion valida para ver el mapa de las sillas."));
            pnlMapa.revalidate();
            pnlMapa.repaint();
            return;
        }
        
        int filas = salaActual.getFilas();
        int columnas = salaActual.getColumnas();
        
        //Acomoda los botones de sillas en una cuadricula segun el tamaño de la sala
        pnlMapa.setLayout(new java.awt.GridLayout(filas, columnas, 6, 6));
        
        //Colores para distinguir el estado de cada asiento
        java.awt.Color colorOcupado = new java.awt.Color(37, 99, 235);//Azul
        java.awt.Color colorLibre = new java.awt.Color(107, 114, 128);//Gris
        java.awt.Color colorHower = new java.awt.Color(22, 163, 74);//Verde
        java.awt.Color colorSeleccionado = new java.awt.Color(234, 179, 8);//Amarillo
        
        //Recorre filas (A, B, C...) y columnas (1, 2, 3...) para crear cada botón de silla
        for(int f = 0; f < filas; f++){
            char letrafila = (char) ('A' + f);
            for(int c = 1; c <= columnas; c++){
                String codigosilla = letrafila + String.valueOf(c);
                javax.swing.JButton btnsilla = new javax.swing.JButton(codigosilla);
                btnsilla.setFocusPainted(false);
                btnsilla.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD,11));
                
                boolean disponible = salaActual.estaDisponible(codigosilla);
                
                if(!disponible){
                    //Silla ocupada: se muestra en azul y no se puede pulsar
                    btnsilla.setOpaque(true);
                    btnsilla.setContentAreaFilled(true);
                    btnsilla.setBackground(colorOcupado);
                    btnsilla.setForeground(java.awt.Color.WHITE);
                    btnsilla.setEnabled(false);
                    btnsilla.setToolTipText("Ocupada");
                }else{
                    //Silla libre: se muestra en gris con efecto verde al pasar el mouse
                    btnsilla.setOpaque(true);
                    btnsilla.setContentAreaFilled(true);
                    btnsilla.setBackground(colorLibre);
                    btnsilla.setForeground(java.awt.Color.WHITE);
                    btnsilla.setEnabled(true);
                    btnsilla.setToolTipText("Libre");
                    
                    btnsilla.addMouseListener(new java.awt.event.MouseAdapter() {
                        //Resalta en verde al poner el cursor encima si no esta seleccionada
                        @Override
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        if (!sillasSeleccionadas.contains(codigosilla) && btnsilla.isEnabled()) {
                            btnsilla.setBackground(colorHower);
                        }
                    }
                        //Vuelve a gris al quitar el cursor si sigue sin seleccionarse
                        @Override
                        public void mouseExited(java.awt.event.MouseEvent e) {
                            if (!sillasSeleccionadas.contains(codigosilla) && btnsilla.isEnabled()) {
                                btnsilla.setBackground(colorLibre);
                            }
                        }
                    });
                    
                    //Marca o desmarca la silla al hacer clic, respetando el limite de boletos
                    btnsilla.addActionListener(new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        int limiteBoletos = obtenerCantidadBoletos();

                        if (sillasSeleccionadas.contains(codigosilla)) {
                            //Quita la seleccion y regresa el boton a gris
                            sillasSeleccionadas.remove(codigosilla);
                            btnsilla.setBackground(colorLibre);
                            btnsilla.setForeground(java.awt.Color.WHITE);
                        } else {
                            //Valida que haya boletos elegidos y no se pase del maximo permitido
                            if (limiteBoletos <= 0) {
                                javax.swing.JOptionPane.showMessageDialog(
                                        VentanaCinePlus.this,
                                        "Selecciona al menos 1 boleto antes de elegir asientos."
                                );
                                return;
                            }
                            if (sillasSeleccionadas.size() >= limiteBoletos) {
                                javax.swing.JOptionPane.showMessageDialog(
                                        VentanaCinePlus.this,
                                        "Solo puedes seleccionar hasta " + limiteBoletos + " silla(s)."
                                );
                                return;
                            }
                            //Agrega la silla a la seleccion y la pinta en amarillo
                            sillasSeleccionadas.add(codigosilla);
                            btnsilla.setBackground(colorSeleccionado);
                            btnsilla.setForeground(java.awt.Color.BLACK);
                        }
                    }
                });
                }
                pnlMapa.add(btnsilla);
            } 
        }
        
        //Refresca el panel para que los cambios visuales se vean de inmediato
        pnlMapa.revalidate();
        pnlMapa.repaint();
    }
    
    //Obtencion de la cantidad de bloetos que ingrese el usuario en el spinner
    private int obtenerCantidadBoletos() {
        Object valor = spnBoletos.getValue();
        if (valor instanceof Integer) {
            return ((Integer) valor).intValue();
        }
        return 0;
    }

    //Cuenta cuantas sillas estan libres actualmente en la sala activa
    private int contarSillasDisponibles() {
        if (salaActual == null || salaActual.getSillas() == null) {
            return 0;
        }

        int libres = 0;
        for (Boolean disponible : salaActual.getSillas().values()) {
            if (disponible != null && disponible) {
                libres++;
            }
        }
        return libres;
    }
    /**
     * Creates new form FrmCarteleraCine
     */
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgPeliculas = new javax.swing.ButtonGroup();
        bgIdioma = new javax.swing.ButtonGroup();
        bgTipoSala = new javax.swing.ButtonGroup();
        pnlPeliculaFuncion = new javax.swing.JPanel();
        lblPoster1 = new javax.swing.JLabel();
        rdoPelicula1 = new javax.swing.JRadioButton();
        rdoPelicula2 = new javax.swing.JRadioButton();
        rdoPelicula3 = new javax.swing.JRadioButton();
        rdoPelicula4 = new javax.swing.JRadioButton();
        lblIdioma = new javax.swing.JLabel();
        rdoSubtitulada = new javax.swing.JRadioButton();
        rdoDoblada = new javax.swing.JRadioButton();
        lblTipoSalon = new javax.swing.JLabel();
        lblHorario = new javax.swing.JLabel();
        rdoNormal = new javax.swing.JRadioButton();
        rdoVIP = new javax.swing.JRadioButton();
        cmbHorario = new javax.swing.JComboBox<>();
        lblCanBoletos = new javax.swing.JLabel();
        spnBoletos = new javax.swing.JSpinner();
        lblSalavalor = new javax.swing.JLabel();
        lblPrecioValor = new javax.swing.JLabel();
        pnlMapaAsientos = new javax.swing.JPanel();
        pnlMapa = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblLeyendaMapa = new javax.swing.JLabel();
        pnlCombos = new javax.swing.JPanel();
        chkPalomitas = new javax.swing.JCheckBox();
        chkHotdog = new javax.swing.JCheckBox();
        spnPalomitas = new javax.swing.JSpinner();
        spnHotdog = new javax.swing.JSpinner();
        pnlResumenCompra = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        btnGenerarResumen = new javax.swing.JButton();
        lblTotalActual = new javax.swing.JLabel();
        btnLimpiarTodo = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtResumen = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SISTEMA CINEPLUS - TAQUILLA Y RESERVA DE ASIENTOS");
        setResizable(false);

        pnlPeliculaFuncion.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "1.FUNCION Y SALA", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 51, 153))); // NOI18N

        lblPoster1.setText("Pelicula:");

        bgPeliculas.add(rdoPelicula1);
        rdoPelicula1.setSelected(true);
        rdoPelicula1.setText("Avengers Doomsday");
        rdoPelicula1.addActionListener(this::rdoPelicula1ActionPerformed);

        bgPeliculas.add(rdoPelicula2);
        rdoPelicula2.setText("Dune: Messiah");
        rdoPelicula2.addActionListener(this::rdoPelicula2ActionPerformed);

        bgPeliculas.add(rdoPelicula3);
        rdoPelicula3.setText("La galerista");
        rdoPelicula3.addActionListener(this::rdoPelicula3ActionPerformed);

        bgPeliculas.add(rdoPelicula4);
        rdoPelicula4.setText("Toy Story 5");
        rdoPelicula4.addActionListener(this::rdoPelicula4ActionPerformed);

        lblIdioma.setText("Idioma:");

        bgIdioma.add(rdoSubtitulada);
        rdoSubtitulada.setText("Original c/subtitulos");
        rdoSubtitulada.addActionListener(this::rdoSubtituladaActionPerformed);

        bgIdioma.add(rdoDoblada);
        rdoDoblada.setSelected(true);
        rdoDoblada.setText("Doblada al español");
        rdoDoblada.addActionListener(this::rdoDobladaActionPerformed);

        lblTipoSalon.setText("Tipo de Sala:");

        lblHorario.setText("Horario");

        bgTipoSala.add(rdoNormal);
        rdoNormal.setSelected(true);
        rdoNormal.setText("Normal");
        rdoNormal.addActionListener(this::rdoNormalActionPerformed);

        bgTipoSala.add(rdoVIP);
        rdoVIP.setText("VIP");
        rdoVIP.addActionListener(this::rdoVIPActionPerformed);

        cmbHorario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "10:30 AM", "12:00 PM", "2:30 PM", "5:00 PM", "8:15 PM" }));
        cmbHorario.addActionListener(this::cmbHorarioActionPerformed);

        lblCanBoletos.setText("Cantidad Boletos");

        spnBoletos.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        spnBoletos.addChangeListener(this::spnBoletosStateChanged);

        lblSalavalor.setText("Sala# 1 (Normal)");

        lblPrecioValor.setText("Precio Boleto: L. 120.00");

        javax.swing.GroupLayout pnlPeliculaFuncionLayout = new javax.swing.GroupLayout(pnlPeliculaFuncion);
        pnlPeliculaFuncion.setLayout(pnlPeliculaFuncionLayout);
        pnlPeliculaFuncionLayout.setHorizontalGroup(
            pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                        .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(rdoPelicula4))
                            .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                                        .addGap(49, 49, 49)
                                        .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(rdoPelicula1)
                                            .addComponent(rdoPelicula2)
                                            .addComponent(rdoPelicula3)))
                                    .addComponent(lblPoster1))
                                .addGap(29, 29, 29)
                                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rdoDoblada)
                                    .addComponent(rdoSubtitulada)
                                    .addComponent(lblIdioma))
                                .addGap(31, 31, 31)
                                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rdoVIP)
                                    .addComponent(lblTipoSalon)
                                    .addComponent(rdoNormal))))
                        .addContainerGap(36, Short.MAX_VALUE))
                    .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                        .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                                .addComponent(lblHorario)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbHorario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48)
                                .addComponent(lblSalavalor)
                                .addGap(18, 18, 18)
                                .addComponent(lblPrecioValor))
                            .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                                .addComponent(lblCanBoletos)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(spnBoletos, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        pnlPeliculaFuncionLayout.setVerticalGroup(
            pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPoster1)
                    .addComponent(lblIdioma)
                    .addComponent(lblTipoSalon))
                .addGap(6, 6, 6)
                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdoPelicula1)
                    .addComponent(rdoDoblada)
                    .addComponent(rdoNormal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdoPelicula2)
                    .addComponent(rdoSubtitulada)
                    .addComponent(rdoVIP))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdoPelicula3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdoPelicula4)
                .addGap(18, 18, 18)
                .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPeliculaFuncionLayout.createSequentialGroup()
                        .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblHorario)
                            .addComponent(cmbHorario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCanBoletos)
                            .addComponent(spnBoletos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlPeliculaFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblSalavalor)
                        .addComponent(lblPrecioValor)))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pnlMapaAsientos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "3. MAPA DE SILLAS", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 51, 153))); // NOI18N

        pnlMapa.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout pnlMapaLayout = new javax.swing.GroupLayout(pnlMapa);
        pnlMapa.setLayout(pnlMapaLayout);
        pnlMapaLayout.setHorizontalGroup(
            pnlMapaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlMapaLayout.setVerticalGroup(
            pnlMapaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 254, Short.MAX_VALUE)
        );

        jLabel11.setText("===PANTALLA===");

        lblLeyendaMapa.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLeyendaMapa.setText("<html>Leyenda: <font color=\"#2563EB\">[Azul]</font> Ocupada <font color=\"#6B7280\">[Gris]</font> Libre <font color=\"#16A34A\">[Verde]</font> Hover <font color=\"#EAB308\">[Amarillo]</font> Seleccionado</html>");

        javax.swing.GroupLayout pnlMapaAsientosLayout = new javax.swing.GroupLayout(pnlMapaAsientos);
        pnlMapaAsientos.setLayout(pnlMapaAsientosLayout);
        pnlMapaAsientosLayout.setHorizontalGroup(
            pnlMapaAsientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMapaAsientosLayout.createSequentialGroup()
                .addGroup(pnlMapaAsientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMapaAsientosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlMapa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlMapaAsientosLayout.createSequentialGroup()
                        .addGroup(pnlMapaAsientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlMapaAsientosLayout.createSequentialGroup()
                                .addGap(187, 187, 187)
                                .addComponent(jLabel11))
                            .addGroup(pnlMapaAsientosLayout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addComponent(lblLeyendaMapa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlMapaAsientosLayout.setVerticalGroup(
            pnlMapaAsientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMapaAsientosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLeyendaMapa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlMapa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnlCombos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "2. SNACK (OPCIONALES)", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 51, 153))); // NOI18N

        chkPalomitas.setText("Combo Palomitas (Grande)");
        chkPalomitas.addActionListener(this::chkPalomitasActionPerformed);

        chkHotdog.setText("Combo Hotdog + Bebida");
        chkHotdog.addActionListener(this::chkHotdogActionPerformed);

        spnPalomitas.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        spnPalomitas.setEnabled(false);

        spnHotdog.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        spnHotdog.setEnabled(false);

        javax.swing.GroupLayout pnlCombosLayout = new javax.swing.GroupLayout(pnlCombos);
        pnlCombos.setLayout(pnlCombosLayout);
        pnlCombosLayout.setHorizontalGroup(
            pnlCombosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCombosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCombosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlCombosLayout.createSequentialGroup()
                        .addComponent(chkHotdog)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(spnHotdog, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCombosLayout.createSequentialGroup()
                        .addComponent(chkPalomitas)
                        .addGap(29, 29, 29)
                        .addComponent(spnPalomitas, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlCombosLayout.setVerticalGroup(
            pnlCombosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCombosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCombosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkPalomitas)
                    .addComponent(spnPalomitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addGroup(pnlCombosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkHotdog)
                    .addComponent(spnHotdog, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlResumenCompra.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "4. RESUMEN Y CONTROLES", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 51, 153))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Total actual de la compra:");

        btnGenerarResumen.setBackground(new java.awt.Color(51, 204, 0));
        btnGenerarResumen.setText("Generar Resumen (Confirmar)");
        btnGenerarResumen.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnGenerarResumen.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnGenerarResumen.addActionListener(this::btnGenerarResumenActionPerformed);

        lblTotalActual.setText("L. 00.00");

        btnLimpiarTodo.setBackground(new java.awt.Color(255, 51, 51));
        btnLimpiarTodo.setText("Limpiar Formulario ");
        btnLimpiarTodo.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLimpiarTodo.addActionListener(this::btnLimpiarTodoActionPerformed);

        txtResumen.setEditable(false);
        txtResumen.setBackground(new java.awt.Color(204, 204, 204));
        txtResumen.setColumns(20);
        txtResumen.setLineWrap(true);
        txtResumen.setRows(5);
        jScrollPane1.setViewportView(txtResumen);

        javax.swing.GroupLayout pnlResumenCompraLayout = new javax.swing.GroupLayout(pnlResumenCompra);
        pnlResumenCompra.setLayout(pnlResumenCompraLayout);
        pnlResumenCompraLayout.setHorizontalGroup(
            pnlResumenCompraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResumenCompraLayout.createSequentialGroup()
                .addGroup(pnlResumenCompraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlResumenCompraLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(pnlResumenCompraLayout.createSequentialGroup()
                        .addGroup(pnlResumenCompraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnLimpiarTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlResumenCompraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(pnlResumenCompraLayout.createSequentialGroup()
                                    .addGap(31, 31, 31)
                                    .addComponent(jLabel7)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lblTotalActual))
                                .addGroup(pnlResumenCompraLayout.createSequentialGroup()
                                    .addGap(57, 57, 57)
                                    .addComponent(btnGenerarResumen, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 53, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlResumenCompraLayout.setVerticalGroup(
            pnlResumenCompraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResumenCompraLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlResumenCompraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(lblTotalActual))
                .addGap(18, 18, 18)
                .addComponent(btnGenerarResumen, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLimpiarTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnlCombos, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlMapaAsientos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlPeliculaFuncion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlResumenCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnlResumenCompra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlPeliculaFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlCombos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlMapaAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkPalomitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkPalomitasActionPerformed
        //Activa o desactiva la cantidad de palomitas segun si el combo esta marcado y recalcula el total
        
        if (chkPalomitas.isSelected()) {
            //Si se marca, habilita el contador y pone 1 combo por defecto
            spnPalomitas.setEnabled(true);
            spnPalomitas.setValue(1);
        } else {
            //Si se desmarca, bloquea el contador y regresa la cantidad a 0
            spnPalomitas.setEnabled(false);
            spnPalomitas.setValue(0);
        }
        actualizarTotalActual();
    }//GEN-LAST:event_chkPalomitasActionPerformed

    private void chkHotdogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkHotdogActionPerformed
        //Activa o desactiva la cantidad de Hotdogs segun si el combo esta marcado y recalcula el total
        
        if (chkHotdog.isSelected()) {
            //Si se marca, habilita el contador y pone 1 combo por defecto
            spnHotdog.setEnabled(true);
            spnHotdog.setValue(1);
        } else {
            //Si se desmarca, bloquea el contador y regresa la cantidad a 0
            spnHotdog.setEnabled(false);
            spnHotdog.setValue(0);
        }
        actualizarTotalActual();
    }//GEN-LAST:event_chkHotdogActionPerformed

    private void rdoPelicula1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoPelicula1ActionPerformed
        //Recarga los horarios disponibles al cambiar la pelicula seleccionada
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoPelicula1ActionPerformed

    private void rdoDobladaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoDobladaActionPerformed
        //Recarga los horarios disponibles al cambiar el idioma o subtitulos
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoDobladaActionPerformed

    private void rdoNormalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoNormalActionPerformed
        //Recarga los horarios disponibles al alternar entre sala normal y VIP
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoNormalActionPerformed

    private void rdoPelicula2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoPelicula2ActionPerformed
        //Recarga los horarios disponibles al cambiar la pelicula seleccionada
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoPelicula2ActionPerformed

    private void rdoPelicula3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoPelicula3ActionPerformed
        //Recarga los horarios disponibles al cambiar la pelicula seleccionada
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoPelicula3ActionPerformed

    private void rdoPelicula4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoPelicula4ActionPerformed
        //Recarga los horarios disponibles al cambiar la pelicula seleccionada
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoPelicula4ActionPerformed

    private void rdoSubtituladaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoSubtituladaActionPerformed
        //Recarga los horarios disponibles al cambiar el idioma o subtitulos
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoSubtituladaActionPerformed

    private void rdoVIPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoVIPActionPerformed
        //Recarga los horarios disponibles al alternar entre sala normal y VIP
        cargarHorariosDisponibles();
    }//GEN-LAST:event_rdoVIPActionPerformed

    private void cmbHorarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbHorarioActionPerformed
        //Sincroniza la funcion, sala y precio cuando el usuario elige otro horario manualmente
        if (!actualizandoHorarios) {
        sincronizarFuncionDesdeHorario();
        }
    }//GEN-LAST:event_cmbHorarioActionPerformed

    private void spnBoletosStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spnBoletosStateChanged
        //Valida que no se pidan mas boletos que sillas libres y ajusta seleccion y total
        
        int solicitados = (Integer) spnBoletos.getValue();
        int disponibles = contarSillasDisponibles();

        //Si hay sala cargada y piden mas boletos de los que quedan libres, se ajusta al tope
        if (salaActual != null && solicitados > disponibles) {
            if (disponibles <= 0) {
                spnBoletos.setValue(0);
                cantidadBoletos = 0;
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "No quedan sillas disponibles en esta sala."
                );
            } else {
                spnBoletos.setValue(disponibles);
                cantidadBoletos = disponibles;
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Solo quedan " + disponibles + " silla(s) disponible(s) en esta sala."
                );
            }
        } else {
            cantidadBoletos = solicitados;
        }

        //Si ya habia mas sillas marcadas que boletos actuales, reinicia el mapa para evitar sobrantes
        if (sillasSeleccionadas.size() > cantidadBoletos) {
            sillasSeleccionadas.clear();
            dibujarMapaSillas();
        }

        actualizarTotalActual();
    }//GEN-LAST:event_spnBoletosStateChanged

    private void btnGenerarResumenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarResumenActionPerformed
        // Toma la selección actual, aparta las sillas elegidas y muestra el resumen en pantalla    

        // Revisa que exista al menos una silla disponible en la sala antes de continuar
        int libres = contarSillasDisponibles();
        if (libres <= 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "No hay sillas disponibles en esta sala para generar un recibo."
            );
            return;
        }        

        // Revisa que haya suficientes sillas libres para los boletos solicitados
        if (cantidadBoletos > libres) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Solo quedan " + libres + " silla(s) disponible(s) en esta sala."
            );
            return;
        }

        // Verifica que se hayan marcado exactamente tantas sillas como boletos
        if (sillasSeleccionadas.size() != cantidadBoletos) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Debes seleccionar exactamente " + cantidadBoletos + " silla(s) en el mapa."
            );
            return;
        }

        // Lee las cantidades de combos marcados (0 si el combo no está seleccionado)
        int cantPal = 0;
        if (chkPalomitas.isSelected()) {
            cantPal = (Integer) spnPalomitas.getValue();
        }

        int cantHot = 0;
        if (chkHotdog.isSelected()) {
            cantHot = (Integer) spnHotdog.getValue();
        }

        // Crea la venta con los datos actuales para generar el ticket
        Venta venta = new Venta(
                funcionActual,
                salaActual,
                cantidadBoletos,
                new ArrayList<String>(sillasSeleccionadas),
                comboPalomitasBase,
                cantPal,
                comboHotdogBase,
                cantHot
        );

        // Apartar las sillas elegidas en la sala para que pasen a estado ocupado
        for (int i = 0; i < sillasSeleccionadas.size(); i++) {
            salaActual.reservarSilla(sillasSeleccionadas.get(i));
        }

        // Muestra el resumen en pantalla y redibuja el mapa con las sillas ya ocupadas
        if (!txtResumen.getText().isEmpty()) {
            txtResumen.append("\n==============================\n\n");
        }
        txtResumen.append(venta.generarResumen() + "\n");
        
        sillasSeleccionadas.clear();
        dibujarMapaSillas();
        actualizarTotalActual();
        
        // Regresa las selecciones al inicio para el siguiente turno manteniendo el historial de recibos
        rdoPelicula1.setSelected(true);
        rdoDoblada.setSelected(true);
        rdoNormal.setSelected(true);

        spnBoletos.setValue(1);
        cantidadBoletos = 1;
        reiniciarCombos();

        cargarHorariosDisponibles();
        actualizarTotalActual();
    }//GEN-LAST:event_btnGenerarResumenActionPerformed

    private void btnLimpiarTodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarTodoActionPerformed
        //Pide confirmacion y si el usuario acepta, reinicia todo el sistema a su estado inicial
        
        int opcion = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de que deseas reiniciar todo? Se borrarán los recibos y las reservas de sillas.",
                "Confirmar reinicio",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        // Si el usuario elige No o cierra la ventana, no hace nada
        if (opcion != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        // Vuelve a crear las funciones y salas para que todas las sillas queden libres como al inicio
        inicializarFunciones();

        // Regresa los controles de función, boletos y combos a su estado inicial
        rdoPelicula1.setSelected(true);
        rdoDoblada.setSelected(true);
        rdoNormal.setSelected(true);

        spnBoletos.setValue(1);
        cantidadBoletos = 1;
        reiniciarCombos();

        // Limpia las sillas seleccionadas y borra el historial de recibos
        sillasSeleccionadas.clear();
        txtResumen.setText("");

        // Recarga los horarios, el mapa de sillas limpio y el total inicial
        cargarHorariosDisponibles();
        actualizarTotalActual();
    }//GEN-LAST:event_btnLimpiarTodoActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaCinePlus().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgIdioma;
    private javax.swing.ButtonGroup bgPeliculas;
    private javax.swing.ButtonGroup bgTipoSala;
    private javax.swing.JButton btnGenerarResumen;
    private javax.swing.JButton btnLimpiarTodo;
    private javax.swing.JCheckBox chkHotdog;
    private javax.swing.JCheckBox chkPalomitas;
    private javax.swing.JComboBox<String> cmbHorario;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCanBoletos;
    private javax.swing.JLabel lblHorario;
    private javax.swing.JLabel lblIdioma;
    private javax.swing.JLabel lblLeyendaMapa;
    private javax.swing.JLabel lblPoster1;
    private javax.swing.JLabel lblPrecioValor;
    private javax.swing.JLabel lblSalavalor;
    private javax.swing.JLabel lblTipoSalon;
    private javax.swing.JLabel lblTotalActual;
    private javax.swing.JPanel pnlCombos;
    private javax.swing.JPanel pnlMapa;
    private javax.swing.JPanel pnlMapaAsientos;
    private javax.swing.JPanel pnlPeliculaFuncion;
    private javax.swing.JPanel pnlResumenCompra;
    private javax.swing.JRadioButton rdoDoblada;
    private javax.swing.JRadioButton rdoNormal;
    private javax.swing.JRadioButton rdoPelicula1;
    private javax.swing.JRadioButton rdoPelicula2;
    private javax.swing.JRadioButton rdoPelicula3;
    private javax.swing.JRadioButton rdoPelicula4;
    private javax.swing.JRadioButton rdoSubtitulada;
    private javax.swing.JRadioButton rdoVIP;
    private javax.swing.JSpinner spnBoletos;
    private javax.swing.JSpinner spnHotdog;
    private javax.swing.JSpinner spnPalomitas;
    private javax.swing.JTextArea txtResumen;
    // End of variables declaration//GEN-END:variables
}
