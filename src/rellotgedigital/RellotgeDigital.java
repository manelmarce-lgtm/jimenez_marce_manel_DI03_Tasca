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
    private String misatgeAlarma = "¡ALARMA ACTIVADA!!!";
    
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
        comprovarAlarma(ara);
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

    public boolean isFormat24h() {
        return format24h;
    }

    public void setFormat24h(boolean format24h) {
        this.format24h = format24h;
        actualizarHora();
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
        if (alarmaActiva) {
            this.alarmaDisparadaMinutActual = false;
        }
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma >= 0 && horaAlarma <= 23) {
            this.horaAlarma = horaAlarma;
            this.alarmaDisparadaMinutActual = false;
        }
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma >= 0 && minutAlarma <= 59) {
            this.minutAlarma = minutAlarma;
            this.alarmaDisparadaMinutActual = false;
        }
    }

    public String getMisatgeAlarma() {
        return misatgeAlarma;
    }

    public void setMensajeAlarma(String misatge) {
        this.misatgeAlarma = misatge;
    }
    
    private synchronized void addAlarmaListener(AlarmaListener listener){
        if(listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }
    
    public synchronized void removeAlarmaListener(AlarmaListener listener) {
        listeners.remove(listener);
    }
    
    private void eventAlarma(){
        AlarmaEvent event = new AlarmaEvent(this, misatgeAlarma, horaAlarma, minutAlarma);
        List<AlarmaListener> copiaListeners;
        synchronized (this) {
            copiaListeners = new ArrayList<>(listeners);
        }
        for (AlarmaListener listener : copiaListeners) {
            listener.saltarAlarma(event);
        }
    }
    
}
