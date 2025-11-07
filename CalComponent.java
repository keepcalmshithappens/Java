package se.liu.jorjo335;
//Only graphic stuff. 

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.*;
import java.util.List;


/**
 * Controlls everything to do with the graphics and drawing of component. 
 */
public class CalComponent extends JComponent{
    private Cal calendar;
    private CalDateHandler calDate;

    private List<String> days = new LinkedList<>();
    private List<String> timeStamps = new LinkedList<>();
    private static final Dimension SIZE = Toolkit.getDefaultToolkit().getScreenSize(); 
    private static final int SCREEN_WIDTH = (int) SIZE.getWidth();
    private static final int SCREEN_HEIGHT = (int) SIZE.getHeight();
    
    private static final int DISPLAY_HEIGHT = ((int) (SCREEN_HEIGHT*0.8));
    private static final int DISPLAY_WIDTH = ((int) (SCREEN_WIDTH*0.8));

    private static final int DAY_HEIGHT = (int) (SCREEN_HEIGHT*0.65);
    private static final int DAY_WIDTH = DISPLAY_WIDTH/8;


    private static final int TIME_START_HEIGHT = 100;
    private static final int RECTANGLE_START_HEIGHT = 90;

    private int timeStampSize;
    private static final int MARGIN = 20;

    private static final int TIME_START_WIDTH = (int) (DISPLAY_WIDTH*0.05);
    private static final int RECTANGLE_START_WIDTH = TIME_START_WIDTH + MARGIN*2;

    private static final int HALF_WIDTH = DAY_WIDTH/2;
    private static final int DATE_Y_POSITION = 80;
    private static final int DAY_END_TIME = 20;
    private static final int DAY_START_TIME = 8; 

    private static final int DAYS_IN_WEEK = 7;
    private static final int TWO_DIGIT_TIME = 10;


    public CalComponent(Cal calendar, CalDateHandler calDate) {
        this.calendar = calendar;
        this.calDate = calDate;
        setUp();
    }

    public void setCalendar(Cal calendar) {
        this.calendar = calendar;
    }

    public Dimension getPreferredSize() {
        return new Dimension(DISPLAY_WIDTH, DISPLAY_HEIGHT);
    }

    /**
     * Adds basic set up like days in a week and time stamps.
     */
    public void setUp() {
        days.add("söndag");
        days.add("måndag");
        days.add("tisdag");
        days.add("onsdag");
        days.add("torsdag");
        days.add("fredag");
        days.add("lördag");
        for (int i = DAY_START_TIME; i < DAY_END_TIME; i++) {
            if (i < TWO_DIGIT_TIME) {
                timeStamps.add("0" + i + ":00");
            } else {
                timeStamps.add(i + ":00");
            }
        }
        timeStampSize = DAY_HEIGHT / timeStamps.size();
    }

    

    /** 
    * Creates the graphics 2d and controls the drawing of the calendar. 
    * @param g
    */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        final Graphics2D g2d = (Graphics2D) g;
        drawCalendar(g2d);
        drawTimestamps(g2d);
        drawAppointments(g2d);
    }

    /**
     * Draws the time stamps for the calendar. 
     * @param g2d
     */
    public void drawTimestamps(Graphics2D g2d){
        for (int i = 0; i < timeStamps.size(); i++) {
            g2d.setColor(Color.BLACK);
            g2d.drawString(timeStamps.get(i), TIME_START_WIDTH, TIME_START_HEIGHT + (timeStampSize * i));
        }
    }

    /**
     *Draws outline for calendar, as well as dates for the entire week and the weekdays. 
     * Draws a magenta outline for today's date. 
     * @param g2d
     */
    public void drawCalendar(Graphics2D g2d){
        for (int i = 0; i < DAYS_IN_WEEK; i++) { 
            if (calDate.getDisplayDates().get(i).equals(LocalDate.now().getDayOfMonth())
                    && calDate.getDisplayWeek() == 0) {
                g2d.setColor(Color.MAGENTA);
            }
            else {
                g2d.setColor(Color.BLACK);
            }
            g2d.drawRect(RECTANGLE_START_WIDTH + DAY_WIDTH * i, RECTANGLE_START_HEIGHT, DAY_WIDTH, DAY_HEIGHT);
            // Display dates
            g2d.drawString(String.valueOf(calDate.getDisplayDates().get(i)), HALF_WIDTH + RECTANGLE_START_WIDTH + DAY_WIDTH * i, DATE_Y_POSITION);

            // Display weekday
            g2d.drawString(days.get(i), RECTANGLE_START_WIDTH + MARGIN + DAY_WIDTH * i, DATE_Y_POSITION);

            // Display year
            g2d.drawString((calDate.getYear() + ""), MARGIN, MARGIN);

            //Display month
            String stringMonth = calDate.getCurrentDisplayMonth();
            g2d.drawString(stringMonth, DISPLAY_WIDTH/2-MARGIN*2, MARGIN);

        }
    }


    /**
    * Draws outline for calendar, as well as dates for the entire week and the weekdays. 
    * Draws a magenta outline for today's date. 
    * @param g2d
    */
    private void drawAppointments(Graphics2D g2d){
        if (!calendar.getAppointments().isEmpty()) {
            for (Appointment app : calendar.getAppointments()) {
                DateType appDate = app.getDate();
                int startTime = app.getStartTime();
                int endTime = app.getEndTime();
                int timeSpan = calculateTimeSpan(startTime, endTime);
                int monthNumber = calDate.getCurrentMonthNumber();
                if (calDate.isNextMonth() && app.getDate().getDay() <= DAYS_IN_WEEK) {
                    monthNumber += 1;
                }
                if (calDate.isPrevMonth() && app.getDate().getDay() >= DAYS_IN_WEEK*2) {
                    monthNumber -= 1;
                }
                int day = calDate.getDisplayDates().indexOf(appDate.getDay());
                if (appDate.getMonth() == monthNumber && appDate.getYear() == calDate.getYear() && day >= 0) {
                    g2d.setColor(app.getColor());
                    int dayWidth = RECTANGLE_START_WIDTH + (DAY_WIDTH * day);
                    Rectangle rect = new Rectangle(dayWidth, RECTANGLE_START_HEIGHT 
                    + ((startTime - DAY_START_TIME) * timeStampSize), DAY_WIDTH, timeStampSize * timeSpan);
                    app.setAppPos(rect);
                    g2d.draw(rect);
                    g2d.drawString(app.getSubject(), dayWidth + MARGIN,
                            RECTANGLE_START_HEIGHT + ((startTime - DAY_START_TIME) * timeStampSize) + MARGIN);
                    for (int i = 0; i < app.getInfo().size(); i++) {
                        g2d.drawString(app.getInfo().get(i), dayWidth + MARGIN,
                        RECTANGLE_START_HEIGHT + ((startTime - DAY_START_TIME) * timeStampSize) + MARGIN*(2+i));
                    }
                }
            }
        }
    }

    /**
     * Calculates difference between start and end time. 
     * @param start
     * @param end
     * @return
     */
    private int calculateTimeSpan(int start, int end) {
        int timeSpan = end - start;
        return timeSpan;
    }
}
