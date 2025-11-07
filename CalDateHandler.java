package se.liu.jorjo335;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;


/**
 * Class that handles the logic and date calculations for the graphic display. 
 */
public class CalDateHandler {
    private LocalDate todaysDate = LocalDate.now();
    private int currentMonthNumber = todaysDate.getMonthValue();
    private int year = todaysDate.getYear();
    private int dayOfMonth = todaysDate.getDayOfMonth();
    private int dayOfWeek = todaysDate.getDayOfWeek().getValue();
    private String currentDisplayMonth = todaysDate.getMonth().toString();
    private int daysInMonth = todaysDate.lengthOfMonth();
    private int daysInPrevMonth = todaysDate.minusMonths(1).lengthOfMonth();
    private int displayDatePreviousWeek;
    private int displayWeek = 0;
    private int displayDate = (dayOfMonth - dayOfWeek);
    private static final int DECEMBER_MONTH_NUMBER = 11;
    private static final int JANUARY_MONTH_NUMBER = 0;
    private static final int DAYS_IN_WEEKS = 7;

    private List<Integer> displayDates = new LinkedList<>();
    private boolean isNextMonth = false;
    private boolean isPrevMonth = false;
    private boolean displayDateIsNegative = false;


    public int getYear() {
        return year;
    }


    public String getCurrentDisplayMonth() {
        return currentDisplayMonth;
    }

    public int getCurrentMonthNumber() {
        return currentMonthNumber;
    }

    public List<Integer> getDisplayDates() {
        return displayDates;
    }

    public int getDisplayWeek() {
        return displayWeek;
    }   

    public int updateDisplayWeek(int i) {
        displayWeek += i;
        return displayWeek;
    }

    public boolean isNextMonth() {
        return isNextMonth;
    }

    public boolean isPrevMonth() {
        return isPrevMonth;
    }

    /** 
    * Updates all values related to a month when switching from one month to another. 
    * @param i monthnr of new, updated month in relation to the current month. 
    */
    public void updateMonth(int i) {
        if (currentMonthNumber == JANUARY_MONTH_NUMBER && i == -1) {
            currentMonthNumber = DECEMBER_MONTH_NUMBER;
            year -= 1;
        } else if (currentMonthNumber == DECEMBER_MONTH_NUMBER && i == 1) {
            currentMonthNumber = JANUARY_MONTH_NUMBER;
            year += 1;
        } else
        currentMonthNumber += i;
        todaysDate = todaysDate.plusMonths(i);
        daysInPrevMonth = todaysDate.minusMonths(1).lengthOfMonth();
        currentDisplayMonth = todaysDate.getMonth().toString();
        daysInMonth = todaysDate.lengthOfMonth();
        isNextMonth = false;
    }

    /**
     * Updates the displayDate with the values of the next week. 
     * Also runs as the calendar is initialized. 
     */
    public void calculateNextDisplayDate() {
        // Updates month to the next if needed. 
        String nextMonthString = todaysDate.plusMonths(1).getMonth().toString();
        String currentMonthString = todaysDate.getMonth().toString();
        if (displayDateIsNegative) {
            updateMonth(1);
            updateDisplayWeek(1);
            displayDateIsNegative = false;
        }
        if (isPrevMonth) {
            currentDisplayMonth = currentMonthString;
            isPrevMonth = false;
            displayDate = displayDates.get(displayDates.size()-1)+1;
        }
        displayDates.clear();
        if (displayDate < 1) {
            updateMonth(-1);
            StringBuilder builder = new StringBuilder();
            builder.append(currentMonthString);
            builder.append(" - ");
            builder.append(nextMonthString);
            currentDisplayMonth = builder.toString();
        }
        for (int i = 0; i < DAYS_IN_WEEKS; i++) {
            // Checks if the days to be displayed goes into the previous month.  
            if (displayDate < 1) {
                displayDateIsNegative = true;
            }
            //Checks if the dates to be displayed goes into the next month. 
            if (displayDate > daysInMonth) {
                if (!isNextMonth) {
                    StringBuilder builder = new StringBuilder();
                    builder.append(currentDisplayMonth);
                    builder.append(" - ");
                    builder.append(nextMonthString);
                    currentDisplayMonth = builder.toString();
                    isNextMonth = true;
                    displayDate = 1;
                }
                displayDates.add(displayDate);
                displayDate += 1;
                displayDatePreviousWeek = daysInMonth - (DAYS_IN_WEEKS + 1 - displayDate);
            }
            // Adds new values to displayDate. 
            else {
                displayDates.add(displayDate);
                displayDate += 1;
                if (!isNextMonth) {
                    displayDatePreviousWeek = displayDate - (DAYS_IN_WEEKS + 1);

                } else {
                    displayDatePreviousWeek = daysInMonth - ((DAYS_IN_WEEKS+1) - displayDate); //
                }
            }
        }
    }

    /** 
    * Calculates the display dates for the week previous the current display week. 
    */
    public void calculatePrevDisplayDate() {
        displayDates.clear();
        String monthString = todaysDate.minusMonths(1).getMonth().toString();
        if (displayDateIsNegative) {    
            displayDateIsNegative = false;
        }
        if (isPrevMonth) {
            updateMonth(-1);
            currentDisplayMonth = monthString;
            isPrevMonth = false;
        }
        if (isNextMonth) {
            currentDisplayMonth = monthString;
            isNextMonth = false;
        }

        for (int i = (DAYS_IN_WEEKS - 1); i >= 0; i--) {
            if (displayDatePreviousWeek < 1) {
                if (!isPrevMonth) {
                    StringBuilder builder = new StringBuilder();
                    builder.append(currentDisplayMonth);
                    builder.append(" - ");
                    builder.append(monthString);
                    currentDisplayMonth = builder.toString();
                    isPrevMonth = true;
                    displayDatePreviousWeek = daysInPrevMonth;
                }
            }
            displayDates.add(0, displayDatePreviousWeek);
            displayDatePreviousWeek -= 1;
            
        }
        displayDate = displayDatePreviousWeek + (DAYS_IN_WEEKS + 1);
    }
}
