package exceptionhandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class fileExampl1 {
    public static void main(String[] args) throws FileNotFoundException {
        try {
            main(args);
        }catch (Error e)
        {
            System.out.println(e.getMessage());
        }
    }
}
