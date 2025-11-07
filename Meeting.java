package se.liu.jorjo335;

import java.awt.Color;
import java.util.LinkedList;
import java.util.List;

/**
 * Class for meetings, which must include a place and a chairman in their description. 
 */
public class Meeting extends Appointment{
    private String place;
    private String chairman;
    private List<String> info = new LinkedList<>();
    private final static Color COLOR = Color.red;

    public Meeting(String subject, DateType date, int startTime, int endTime, String place, String chairman) {
        super(subject, date, startTime, endTime, COLOR);
        this.place = place;
        this.chairman = chairman;

    }

    @Override
    public List<String> getInfo() {
        info.clear();
        info.add("Plats: " + place);
        info.add("Ordförande: " + chairman);
        return info;
    }


}
