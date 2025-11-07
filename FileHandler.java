package se.liu.jorjo335;
import java.io.*;
import java.util.logging.*;

/**
 * Handles creation of files, as well as writing to and reading to files. 
 */
public class FileHandler {
    /**
     * Creates new file and save content of the current calendar. 
     * @param filename
     * @param object
     */

    public boolean createFile(String filename, Cal object){
        try {
            FileOutputStream out = new FileOutputStream(filename);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(out);
            objectOutputStream.writeObject(object);
            objectOutputStream.flush();
            objectOutputStream.close();
            out.close();
            return true;
        } 
        catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            Logger logger = Logger.getAnonymousLogger();
            logger.log(Level.WARNING, filename, e);
            return false; 
        }
    }

    /**
     * Reads content from file with given filename. If the given file does not exists, return null. 
     * @param filename
     * @return calendar 
     */
    public Cal readFile(File file){
        Cal readCal = null;
        Logger logger = Logger.getAnonymousLogger();
        try {
            FileInputStream fileIn = new FileInputStream(file);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            readCal = (Cal) in.readObject();
            in.close();
            fileIn.close();
            return readCal;
        } catch (IOException i) {
            readCal = null;
            System.out.println("File not found");
            i.printStackTrace();
            logger.log(Level.WARNING, file.toString(), i);
            return readCal;
        } catch (ClassNotFoundException c) {
            System.out.println("Employee class not found");
            c.printStackTrace();
            logger.log(Level.WARNING, file.toString(), c);
            return readCal;
        }
    }
}
