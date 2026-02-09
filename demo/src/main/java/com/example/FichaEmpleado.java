package com.example;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

/**
 * EJERCICIO DE PRÁCTICA - FICHA DE EMPLEADO
 * 
 * Objetivo: Desarrollar una aplicación de escritorio en Java con Swing que permita
 * gestionar la ficha de un empleado introduciendo el nombre, seleccionando el 
 * departamento, indicando los años de experiencia, eligiendo el tipo de contrato,
 * marcando los idiomas que domina y contando las consonantes del nombre.
 * 
 * Requisitos:
 * 1. Interfície gràfica
 *    - Layout organizado con GridLayout para distribuir los componentes.
 *    - Finestra principal de 500x550 píxeles con título adecuado.
 * 
 * 2. Entrada de datos
 *    - Campo de texto (JTextField) para el nombre del empleado.
 *    - ComboBox (JComboBox) para seleccionar el departamento 
 *      (Ventas, Marketing, IT, RRHH, Dirección).
 *    - Slider (JSlider) para los años de experiencia (0-40), con etiquetas y ticks.
 *    - RadioButtons (JRadioButton + ButtonGroup) para tipo de contrato 
 *      (Indefinido, Temporal, Prácticas).
 *    - CheckBoxes (JCheckBox) para idiomas (Inglés, Francés, Alemán).
 * 
 * 3. Funcionalidades
 *    - Mostrar Ficha: botón que muestra el resumen en un JLabel con formato:
 *      "Empleado: [Nombre] | Dept: [Dept] | Exp: [Años] años | Contrato: [Tipo]"
 *    - Aviso: si el contrato es "Prácticas" y la experiencia > 5, mostrar JOptionPane.
 *    - Contar consonantes: seleccionar una consonante desde un JComboBox y contar
 *      cuántas veces aparece en el nombre.
 *    - La etiqueta de años debe actualizarse dinámicamente con el slider.
 * 
 * 4. Listeners necesarios
 *    - ActionListener: botones y combo de departamento
 *    - ChangeListener: slider de experiencia
 *    - ItemListener: checkboxes de idiomas
 */

// La clase extiende JFrame (para ser una ventana) e implementa los listeners necesarios
public class FichaEmpleado extends JFrame implements ActionListener, ChangeListener, ItemListener {

    // ============================================================
    // ATRIBUTOS DE CLASE - Componentes accesibles desde todos los métodos
    // Se declaran aquí porque se usan tanto en el constructor como en los listeners
    // ============================================================

    // Campo de texto para el nombre del empleado
    private JTextField txtNombre;

    // ComboBox para seleccionar el departamento
    private JComboBox<String> comboDepartamento;

    // Slider para los años de experiencia
    private JSlider sliderExperiencia;

    // Etiqueta que muestra dinámicamente los años seleccionados en el slider
    private JLabel lblAnyosSeleccionados;

    // RadioButtons para el tipo de contrato
    private JRadioButton rbIndefinido;
    private JRadioButton rbTemporal;
    private JRadioButton rbPracticas;

    // CheckBoxes para los idiomas
    private JCheckBox chkIngles;
    private JCheckBox chkFrances;
    private JCheckBox chkAleman;

    // Etiqueta que muestra los idiomas seleccionados en tiempo real
    private JLabel lblIdiomasSeleccionados;

    // Etiqueta donde se muestra la ficha completa del empleado
    private JLabel lblFichaResultado;

    // ComboBox para seleccionar qué consonante contar
    private JComboBox<String> comboConsonante;

    // Etiqueta para mostrar el resultado del conteo de consonantes
    private JLabel lblConsonantesResultado;

    // ============================================================
    // CONSTRUCTOR - Aquí se monta toda la interfaz gráfica
    // ============================================================
    public FichaEmpleado() {

        // Configuración básica de la ventana
        this.setTitle("Ficha de Empleado");
        this.setSize(500, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel principal con GridLayout: 13 filas x 2 columnas, con separación de 5px
        // Cada fila tendrá: etiqueta descriptiva + componente de entrada
        JPanel panelPrincipal = new JPanel(new GridLayout(13, 2, 5, 5));

        // --- FILA 1: Nombre del empleado ---
        panelPrincipal.add(new JLabel("Nombre del empleado:"));
        txtNombre = new JTextField();
        panelPrincipal.add(txtNombre);

        // --- FILA 2: Departamento (JComboBox) ---
        panelPrincipal.add(new JLabel("Departamento:"));
        // Array con las opciones del combo
        String[] departamentos = {"Ventas", "Marketing", "IT", "RRHH", "Dirección"};
        comboDepartamento = new JComboBox<>(departamentos);
        panelPrincipal.add(comboDepartamento);

        // --- FILA 3: Slider de experiencia ---
        panelPrincipal.add(new JLabel("Años de experiencia:"));
        // JSlider(orientación, mínimo, máximo, valor inicial)
        sliderExperiencia = new JSlider(JSlider.HORIZONTAL, 0, 40, 0);
        // Configurar las marcas del slider
        sliderExperiencia.setMajorTickSpacing(10);  // Marcas grandes cada 10
        sliderExperiencia.setMinorTickSpacing(2);    // Marcas pequeñas cada 2
        sliderExperiencia.setPaintTicks(true);        // Mostrar las marcas
        sliderExperiencia.setPaintLabels(true);       // Mostrar los números
        // Conectar el ChangeListener al slider
        sliderExperiencia.addChangeListener(this);
        panelPrincipal.add(sliderExperiencia);

        // --- FILA 4: Etiqueta dinámica del año seleccionado ---
        panelPrincipal.add(new JLabel("Años seleccionados:"));
        lblAnyosSeleccionados = new JLabel("0");
        panelPrincipal.add(lblAnyosSeleccionados);

        // --- FILA 5: Tipo de contrato (JRadioButton) ---
        panelPrincipal.add(new JLabel("Tipo de contrato:"));
        // Panel auxiliar para agrupar visualmente los 3 radio buttons en una celda
        JPanel panelRadios = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbIndefinido = new JRadioButton("Indefinido");
        rbTemporal = new JRadioButton("Temporal");
        rbPracticas = new JRadioButton("Prácticas");
        // Seleccionar uno por defecto
        rbIndefinido.setSelected(true);
        // ButtonGroup: agrupación LÓGICA - solo permite seleccionar uno a la vez
        // No es un componente visual, solo controla la exclusión mutua
        ButtonGroup grupoContrato = new ButtonGroup();
        grupoContrato.add(rbIndefinido);
        grupoContrato.add(rbTemporal);
        grupoContrato.add(rbPracticas);
        // Añadir los radio buttons al panel visual
        panelRadios.add(rbIndefinido);
        panelRadios.add(rbTemporal);
        panelRadios.add(rbPracticas);
        panelPrincipal.add(panelRadios);

        // --- FILA 6: Idiomas (JCheckBox) ---
        panelPrincipal.add(new JLabel("Idiomas:"));
        // Panel auxiliar para agrupar visualmente los checkboxes
        JPanel panelIdiomas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        chkIngles = new JCheckBox("Inglés");
        chkFrances = new JCheckBox("Francés");
        chkAleman = new JCheckBox("Alemán");
        // Conectar ItemListener a cada checkbox para detectar cambios en tiempo real
        chkIngles.addItemListener(this);
        chkFrances.addItemListener(this);
        chkAleman.addItemListener(this);
        panelIdiomas.add(chkIngles);
        panelIdiomas.add(chkFrances);
        panelIdiomas.add(chkAleman);
        panelPrincipal.add(panelIdiomas);

        // --- FILA 7: Etiqueta dinámica de idiomas seleccionados ---
        panelPrincipal.add(new JLabel("Idiomas seleccionados:"));
        lblIdiomasSeleccionados = new JLabel("Ninguno");
        panelPrincipal.add(lblIdiomasSeleccionados);

        // --- FILA 8: Botón "Mostrar Ficha" ---
        panelPrincipal.add(new JLabel("")); // Celda vacía para alinear
        JButton btnMostrarFicha = new JButton("Mostrar Ficha");
        btnMostrarFicha.addActionListener(this); // Conectar ActionListener
        panelPrincipal.add(btnMostrarFicha);

        // --- FILA 9: Resultado de la ficha ---
        lblFichaResultado = new JLabel(" ");
        // Se añade ocupando las 2 columnas (se verá en una sola línea larga)
        panelPrincipal.add(lblFichaResultado);
        panelPrincipal.add(new JLabel("")); // Celda de relleno

        // --- FILA 10: Seleccionar consonante ---
        panelPrincipal.add(new JLabel("Selecciona una consonante:"));
        String[] consonantes = {"B", "C", "D", "F", "G", "H", "J", "K", "L", "M",
                "N", "P", "Q", "R", "S", "T", "V", "W", "X", "Y", "Z"};
        comboConsonante = new JComboBox<>(consonantes);
        panelPrincipal.add(comboConsonante);

        // --- FILA 11: Botón "Contar Consonantes" ---
        panelPrincipal.add(new JLabel("")); // Celda vacía
        JButton btnContarConsonantes = new JButton("Contar Consonantes");
        btnContarConsonantes.addActionListener(this);
        panelPrincipal.add(btnContarConsonantes);

        // --- FILA 12: Resultado del conteo ---
        panelPrincipal.add(new JLabel("Número de consonantes:"));
        lblConsonantesResultado = new JLabel("0");
        panelPrincipal.add(lblConsonantesResultado);

        // Añadir el panel principal a la ventana
        this.add(panelPrincipal);

        // Hacer visible la ventana
        this.setVisible(true);
    }

    // ============================================================
    // ACTIONLISTENER - Se ejecuta al pulsar botones
    // ============================================================
    @Override
    public void actionPerformed(ActionEvent evt) {

        // getActionCommand() devuelve el texto del botón pulsado
        String comando = evt.getActionCommand();

        // --- Botón "Mostrar Ficha" ---
        if (comando.equals("Mostrar Ficha")) {

            // Obtener el nombre del campo de texto
            String nombre = txtNombre.getText();

            // Obtener el departamento seleccionado del combo
            // getSelectedItem() devuelve Object, hay que hacer casting a String
            String departamento = (String) comboDepartamento.getSelectedItem();

            // Obtener los años del slider
            int anyos = sliderExperiencia.getValue();

            // Determinar qué radio button está seleccionado
            // Como no hay un método directo del ButtonGroup, comprobamos cada uno
            String tipoContrato = "";
            if (rbIndefinido.isSelected()) {
                tipoContrato = "Indefinido";
            } else if (rbTemporal.isSelected()) {
                tipoContrato = "Temporal";
            } else if (rbPracticas.isSelected()) {
                tipoContrato = "Prácticas";
            }

            // AVISO: Si el contrato es "Prácticas" y la experiencia supera 5 años
            if (tipoContrato.equals("Prácticas") && anyos > 5) {
                JOptionPane.showMessageDialog(this,
                        "⚠ Un empleado con más de 5 años de experiencia no debería tener contrato de prácticas.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
            }

            // Mostrar la ficha completa en la etiqueta de resultado
            lblFichaResultado.setText("Empleado: " + nombre +
                    " | Dept: " + departamento +
                    " | Exp: " + anyos + " años" +
                    " | Contrato: " + tipoContrato);
        }

        // --- Botón "Contar Consonantes" ---
        if (comando.equals("Contar Consonantes")) {

            // Obtener el nombre y la consonante seleccionada
            String nombre = txtNombre.getText().toUpperCase(); // Pasar a mayúsculas para comparar
            String consonante = (String) comboConsonante.getSelectedItem();

            // Contar cuántas veces aparece la consonante en el nombre
            int contador = 0;
            for (int i = 0; i < nombre.length(); i++) {
                // charAt(i) devuelve el carácter en la posición i
                // Lo convertimos a String para poder comparar con equals()
                if (String.valueOf(nombre.charAt(i)).equals(consonante)) {
                    contador++;
                }
            }

            // Mostrar el resultado
            lblConsonantesResultado.setText(String.valueOf(contador));
        }
    }

    // ============================================================
    // CHANGELISTENER - Se ejecuta cuando cambia el valor del slider
    // ============================================================
    @Override
    public void stateChanged(ChangeEvent evt) {
        // Actualizar la etiqueta con el valor actual del slider
        // getValue() devuelve el valor numérico actual del JSlider
        int anyos = sliderExperiencia.getValue();
        lblAnyosSeleccionados.setText(String.valueOf(anyos));
    }

    // ============================================================
    // ITEMLISTENER - Se ejecuta cuando se marca/desmarca un checkbox
    // ============================================================
    @Override
    public void itemStateChanged(ItemEvent evt) {
        // Construir una cadena con todos los idiomas marcados
        String idiomas = "";

        // isSelected() devuelve true si el checkbox está marcado
        if (chkIngles.isSelected()) {
            idiomas += "Inglés ";
        }
        if (chkFrances.isSelected()) {
            idiomas += "Francés ";
        }
        if (chkAleman.isSelected()) {
            idiomas += "Alemán ";
        }

        // Si no hay ninguno marcado, mostrar "Ninguno"
        if (idiomas.isEmpty()) {
            idiomas = "Ninguno";
        }

        // Actualizar la etiqueta
        lblIdiomasSeleccionados.setText(idiomas);
    }

    // ============================================================
    // MAIN - Punto de entrada de la aplicación
    // ============================================================
    public static void main(String[] args) {
        new FichaEmpleado();
    }
}