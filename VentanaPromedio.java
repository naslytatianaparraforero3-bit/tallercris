package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import clases.ModeloDatos;
import entidades.Estudiante;
import logica.Procesos;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JLabel etiTitulo, etiNombre, etiMateria, etiDocumento, etiN1, etiN2, etiN3, etiResultado, etiRes;
    private JTextField txtNombre, txtMateria, txtDocumento, txtN1, txtN2, txtN3;
    private JButton btnCalcular, btnLimpiar, btnConsultar, btnLista, btnActualizarEst, btnEliminar;
    private JTextArea texArea;
    private JScrollPane scroll;
    
    Estudiante miEst;
    Procesos miProceso;
    ModeloDatos miModeloDatos;

    public VentanaPromedio() {
        miProceso = new Procesos();
        miModeloDatos = new ModeloDatos();
        
        setTitle("Gestor de Rendimiento Estudiantil");
        setSize(800, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245)); 
        
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        getContentPane().setLayout(null);
        
        Font fuenteEtiqueta = new Font("Segoe UI", Font.BOLD, 14);
        Font fuenteBotones = new Font("Segoe UI", Font.PLAIN, 12);

        etiTitulo = new JLabel("ANÁLISIS DE CALIFICACIONES", SwingConstants.CENTER);
        etiTitulo.setBounds(0, 20, 800, 40);
        etiTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        etiTitulo.setForeground(new Color(44, 62, 80)); 

        // --- Campos de texto ---
        etiNombre = new JLabel("Estudiante:");
        etiNombre.setBounds(50, 90, 100, 30);
        etiNombre.setFont(fuenteEtiqueta);
        
        txtNombre = new JTextField();
        txtNombre.setBounds(150, 90, 550, 30);

        etiMateria = new JLabel("Asignatura:");
        etiMateria.setBounds(50, 140, 100, 30);
        etiMateria.setFont(fuenteEtiqueta);
        
        txtMateria = new JTextField();
        txtMateria.setBounds(150, 140, 250, 30);

        etiDocumento = new JLabel("ID / Matrícula:");
        etiDocumento.setBounds(420, 140, 100, 30);
        etiDocumento.setFont(fuenteEtiqueta);
        
        txtDocumento = new JTextField();
        txtDocumento.setBounds(530, 140, 170, 30);

        // --- Notas ---
        int yNotas = 200;
        etiN1 = new JLabel("Parcial 1:");
        etiN1.setBounds(50, yNotas, 80, 30);
        txtN1 = new JTextField();
        txtN1.setBounds(50, yNotas + 30, 80, 35);
        
        etiN2 = new JLabel("Parcial 2:");
        etiN2.setBounds(180, yNotas, 80, 30);
        txtN2 = new JTextField();
        txtN2.setBounds(180, yNotas + 30, 80, 35);
        
        etiN3 = new JLabel("Final:");
        etiN3.setBounds(310, yNotas, 80, 30);
        txtN3 = new JTextField();
        txtN3.setBounds(310, yNotas + 30, 80, 35);

        // --- Resultados ---
        etiResultado = new JLabel("ESTADO:");
        etiResultado.setBounds(420, yNotas + 5, 100, 30);
        etiResultado.setFont(fuenteEtiqueta);
        
        etiRes = new JLabel("Esperando datos...");
        etiRes.setBounds(420, yNotas + 30, 350, 40);
        etiRes.setFont(new Font("Segoe UI", Font.ITALIC, 16));

        // --- Botones ---
        int yBotones = 320;
        btnCalcular = new JButton("Procesar");
        btnCalcular.setBounds(50, yBotones, 110, 40);
        btnCalcular.addActionListener(this);
        
        btnLimpiar = new JButton("Nuevo");
        btnLimpiar.setBounds(170, yBotones, 110, 40);
        btnLimpiar.addActionListener(this);
        
        btnConsultar = new JButton("Buscar");
        btnConsultar.setBounds(290, yBotones, 110, 40);
        btnConsultar.addActionListener(this);
        
        btnLista = new JButton("Ver Todo");
        btnLista.setBounds(410, yBotones, 110, 40);
        btnLista.addActionListener(this);

        btnEliminar = new JButton("Baja");
        btnEliminar.setBounds(530, yBotones, 80, 40);
        btnEliminar.addActionListener(this);
        
        btnActualizarEst = new JButton("Modificar");
        btnActualizarEst.setBounds(620, yBotones, 100, 40);
        btnActualizarEst.addActionListener(this);

        // --- Area de Consola ---
        scroll = new JScrollPane();
        scroll.setBounds(50, 380, 680, 180);
        texArea = new JTextArea();
        texArea.setBackground(new Color(236, 240, 241));
        texArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        scroll.setViewportView(texArea);

        // Agregar al panel
        add(etiTitulo); add(etiNombre); add(txtNombre);
        add(etiMateria); add(etiDocumento); add(txtMateria);
        add(txtDocumento); add(etiN1); add(txtN1);
        add(etiN2); add(txtN2); add(etiN3);
        add(txtN3); add(etiResultado); add(etiRes);
        add(btnCalcular); add(btnLimpiar); add(btnConsultar);
        add(btnLista); add(scroll); add(btnEliminar);
        add(btnActualizarEst);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            calcular();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        } else if (e.getSource() == btnConsultar) {
            consultar();
        } else if (e.getSource() == btnLista) {
            lista();
            new VentanaRegistros(miModeloDatos.estudiantesMap).setVisible(true);
        } else if (e.getSource() == btnEliminar) {
            eliminar();
        } else if (e.getSource() == btnActualizarEst) {
            ActualizarEstudiante();
        }
    }

    
    private void eliminar() {
        String id = JOptionPane.showInputDialog("Ingrese el ID del registro a remover:");
        if (id != null) {
            JOptionPane.showMessageDialog(null, "Estado: " + miModeloDatos.eliminarEstudiante(Integer.parseInt(id)));
        }
    }

    private void consultar() {
        String id = JOptionPane.showInputDialog("ID del estudiante a localizar:");
        if (id != null) {
            Estudiante encontrado = miModeloDatos.consultaEstudiante(Integer.parseInt(id));
            if (encontrado != null) {
                txtNombre.setText(encontrado.getNombre());
                txtMateria.setText(encontrado.getMateria());
                txtDocumento.setText(encontrado.getDocumento() + "");
                txtN1.setText(encontrado.getNota1() + "");
                txtN2.setText(encontrado.getNota2() + "");
                txtN3.setText(encontrado.getNota3() + "");
                texArea.setText("Reporte: El promedio actual es " + encontrado.getPromedio());
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún registro con ese ID.", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void calcular() {
        
        if (validaCampo(txtN1.getText(), txtN1) && validaCampo(txtN2.getText(), txtN2) && validaCampo(txtN3.getText(), txtN3)) {
            miEst = new Estudiante();
            miEst.setDocumento(Integer.parseInt(txtDocumento.getText()));
            miEst.setNombre(txtNombre.getText());
            miEst.setMateria(txtMateria.getText());
            miEst.setNota1(Double.parseDouble(txtN1.getText()));
            miEst.setNota2(Double.parseDouble(txtN2.getText()));
            miEst.setNota3(Double.parseDouble(txtN3.getText()));

            double prom = miProceso.calcularPromedio(miEst.getNota1(), miEst.getNota2(), miEst.getNota3());
            miEst.setPromedio(prom);
            miModeloDatos.registrarEstudiante(miEst);

            if (prom >= 3.5) {
                etiRes.setText("¡Aprobado! Puntaje: " + String.format("%.2f", prom));
                etiRes.setForeground(new Color(39, 174, 96)); // Verde
            } else if (prom > 2.5) {
                etiRes.setText("En recuperación. Puntaje: " + String.format("%.2f", prom));
                etiRes.setForeground(new Color(243, 156, 18)); // Naranja
            } else {
                etiRes.setText("Reprobado. Puntaje: " + String.format("%.2f", prom));
                etiRes.setForeground(new Color(192, 57, 43)); // Rojo
            }
        }
    }
    
    
    private void limpiar() {
        txtNombre.setText(""); txtMateria.setText(""); txtDocumento.setText("");
        txtN1.setText(""); txtN2.setText(""); txtN3.setText("");
        etiRes.setText("Esperando datos...");
        etiRes.setForeground(Color.BLACK);
        texArea.setText("");
    }

    private boolean validaCampo(String n, JTextField txtNota) {
        if (miProceso.validarNota(n)) {
            txtNota.setBackground(Color.WHITE);
            return true;
        } else {
            txtNota.setBackground(new Color(255, 204, 203));
            return false;
        }
    }
    
    private void ActualizarEstudiante() {

        miEst = new Estudiante();
        miEst.setDocumento(Integer.parseInt(txtDocumento.getText()));
        miEst.setNombre(txtNombre.getText());
        miEst.setMateria(txtMateria.getText());
        miEst.setNota1(Double.parseDouble(txtN1.getText()));
        miEst.setNota2(Double.parseDouble(txtN2.getText()));
        miEst.setNota3(Double.parseDouble(txtN3.getText()));
        miEst.setPromedio(miProceso.calcularPromedio(miEst.getNota1(), miEst.getNota2(), miEst.getNota3()));

        String resultado = miModeloDatos.actualizarEstudiante(miEst);
        JOptionPane.showMessageDialog(null, "Sistema: " + resultado);
    }
    
    private void lista() {
        texArea.setText(miModeloDatos.imprimirListaEstudiantes());
    }
}