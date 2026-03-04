package gui;

import java.util.HashMap;
import javax.swing.*;
import java.awt.Font;
import entidades.Estudiante;

public class VentanaRegistros extends JFrame {

    public VentanaRegistros(HashMap<Integer, Estudiante> mapa) {
        setTitle("Archivo Maestro de Estudiantes");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JTextArea areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Consolas", Font.PLAIN, 13));
        
        StringBuilder sb = new StringBuilder();
        sb.append("==========================================\n");
        sb.append("   REPORTE GENERAL DE INSCRITOS\n");
        sb.append("==========================================\n\n");
        
        if (mapa.isEmpty()) {
            sb.append(" No hay registros en el sistema actualmente.");
        } else {
            for (Estudiante est : mapa.values()) {
                sb.append(String.format("ID: %-10d | Estudiante: %-15s\n", est.getDocumento(), est.getNombre()));
                sb.append(String.format("Materia: %-12s | Promedio: %-5.2f\n", est.getMateria(), est.getPromedio()));
                sb.append("------------------------------------------\n");
            }
        }
        
        areaTexto.setText(sb.toString());
        JScrollPane scroll = new JScrollPane(areaTexto);
        add(scroll);
    }
}