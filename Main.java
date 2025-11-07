package se.liu.jorjo335;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.logging.*;

/**
 * Class that initializes the program. Allows user to open file from directory.
 * If the file exists, opens a calendar with the content of that file. 
 * If the file does not exists, create a new calendar with the string input as calendar name. 
 */
public class Main {
    public static void main(String[] args) {
        Cal calendar = openFile();
        init(calendar);
    }

    /**
     * Allows user to brows and select a calendar to open from catalog.  
     */
    public static Cal openFile(){
        Cal calendar = null;
        JFileChooser jf = new JFileChooser();
        Logger logger = Logger.getAnonymousLogger();
        JFrame frame = new JFrame("365");
        JOptionPane.showMessageDialog(frame, "Välj kalenderfil som ska läsas in. För att skapa en ny kalender, skriv in namnet på den nya kalendern.");
        jf.showOpenDialog(null);
        File f = jf.getSelectedFile();
        if (f.exists()) {
            try {
                FileInputStream fileIn = new FileInputStream(f);
                ObjectInputStream in = new ObjectInputStream(fileIn);
                calendar = (Cal) in.readObject();
                in.close();
                fileIn.close();
            } catch (IOException i) {
                i.printStackTrace();
                logger.log(Level.WARNING, f.toString(), i);
                return calendar;
            } catch (ClassNotFoundException c) {
                System.out.println("Employee class not found");
                c.printStackTrace();
                logger.log(Level.WARNING, f.toString(), c);
                return calendar;
            }
        } else {
            calendar = new Cal(f + ".ser");
        }
        return calendar;
    }

    /**
    * Initializes the rest of the program. 
    */
    public static void init(Cal calendar){
        CalViewer calViewer = new CalViewer(calendar);
        calViewer.show();
    }
}
