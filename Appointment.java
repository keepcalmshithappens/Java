package se.liu.jorjo335;

import java.awt.Color;
import java.awt.Rectangle;
import java.util.List;
import javax.swing.JComponent;

/**
 * Abstract class that implements the general functions for all appointments. 
 * Is extended in Activity and Meeting.
 */
public abstract class Appointment extends JComponent{
    private String subject;
    private DateType date;
    private int startTime;
    private int endTime;
    protected Color color;
    private Rectangle appPos = null;

    protected Appointment(String subject, DateType date, int startTime, int endTime, Color color) {
        this.subject = subject;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.color = color;
    }

    public String getSubject() {
        return subject;
    }

    public DateType getDate() {
        return date;
    }

    public int getStartTime(){
        return startTime;
    }

    public int getEndTime(){
        return endTime;
    }

    public void setAppPos(Rectangle appPos) {
        this.appPos = appPos;
    }

    public Rectangle getAppPos() {
        return appPos;
    }

    protected Color getColor(){
        return color;
    }   

    abstract public List<String> getInfo();

}
