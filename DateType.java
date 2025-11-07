package se.liu.jorjo335;
import java.io.Serializable;


/**
 * Instance of class created when creating an appointment. 
 * Contains the of the given appointment with day, month and year. 
 * Uses some "magic constanst" that are used to pick out the date, month and year
 * from user input in the form "ddmmyyyy".
 */
public class DateType implements Serializable {
    private int year;
    private int month;
    private int day;
    private int date;

    public DateType(String date) {
        year = Integer.parseInt(date.substring(4, 8));
        month = Integer.parseInt(date.substring(2, 4));
        day = Integer.parseInt(date.substring(0, 2));
        this.date = Integer.parseInt(date);
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getYear() {
        return year;
    }

    public int getDate(){
        return date;
    }


}
