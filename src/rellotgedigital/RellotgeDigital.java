/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rellotgedigital;

import java.awt.Font;
import java.beans.Beans;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 *
 * @author manue
 */
public class RellotgeDigital extends JLabel implements Serializable{
    //Propietas dels components
    private boolean format24h = true;
    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String mensajeAlarma = "¡ALARMA ACTIVADA!!!";
    
    //EVENTS I TEMPORITZADOR
    private final List<AlarmaListener> listeners = new ArrayList<>();
    private final Timer timer;
    private boolean alarmaDisparadaMinutActual = false;
    
    private static final DateTimeFormatter FORMAT_24H = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter FORMAT_12H = DateTimeFormatter.ofPattern("hh:mm:ss a");
    
    public RellotgeDigital() {
        setFont(new Font("SansSerif", Font.BOLD, 28));
        setHorizontalAlignment(SwingConstants.CENTER);
        actualizarHora();
        timer = new Timer(1000, e -> actualizarHora());
        timer.start();
    }
    
    
    private void actualizarHora(){
        LocalTime ara = LocalTime.now();
        if(format24h){
            setText(ara.format(FORMAT_24H));
        } else{
            setText(ara.format(FORMAT_12H));
        }
        comprobarAlarma(ara);
    }
    
    private void comprovarAlarma(LocalTime ara){
        if(Beans.isDesignTime() || !alarmaActiva){
            return;
        }
        
        if(ara.getHour() == horaAlarma && ara.getMinute() == minutAlarma){
            if(!alarmaDisparadaMinutActual){
                alarmaDisparadaMinutActual = true;
                eventAlarma();
            }
        } else{
            alarmaDisparadaMinutActual = false;
        }
    }
    
    
    
}
