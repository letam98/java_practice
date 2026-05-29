package exceptionhandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ildnotfound1 {
    public static void main(String[] args) {
        try {
            File file= new File("D:/abc");
            FileInputStream fileInputStream=new FileInputStream(file);
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
