package se.liu.jorjo335;

import java.awt.Color;
import java.util.LinkedList;
import java.util.List;

/**
 * Class for activities, which must include notes about the meeting. 
 */
public class Activity extends Appointment{
    private String notes;
    private List<String> info = new LinkedList<>();
    private final static Color COLOR = Color.green;


    public Activity(String subject, DateType date, int startTime, int endTime, String notes) {
        super(subject, date, startTime, endTime, COLOR);
        this.notes = notes;
    }


    @Override
    public List<String> getInfo() {
        info.clear();
        info.add(notes);
        return info;
    }

}
