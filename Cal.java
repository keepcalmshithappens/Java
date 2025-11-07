package se.liu.jorjo335;
import java.util.LinkedList;
import java.io.Serializable;
import java.util.List;

/**
 * Handles calendars, which includes a calendar name and a list of appointments. 
 * When an appointment is added or deleted, this list is updated. 
 */
public class Cal implements Serializable {
    private String calName;
    private List<Appointment> appointments = new LinkedList<>();
    
    public Cal(String calName) {
        this.calName = calName;
    }

    public String getCalName() {
        return calName;
    }

    public void addAppointmentToCalender(Appointment appointment){
        appointments.add(appointment);
    }

    public void removeAppointmentFromCalender(Appointment appointment){
        appointments.remove(appointment);
    }

    public List<Appointment> getAppointments(){
        return appointments;
    }
}
