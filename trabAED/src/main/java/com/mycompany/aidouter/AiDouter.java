/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aidouter;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class AiDouter {

    public static void main(String[] args) {
        AiDocter docter = new AiDocter();
        String filePath = "Data_EN.txt";
         try {
       File file = new File(filePath);
        Scanner scanner = new Scanner(file);

        // Read illnesses and symptoms from the file
        docter.readFile(scanner);

        // Allow the user to input symptoms
        docter.patientSymptoms();

        // Display recorded symptoms inline
        docter.getSymptoms();
        
        // show disease matching atleast 1 symptoms 

        docter.showDisease(1);
        // Show diseases matching at least 2 symptoms
        docter.showDisease(2);
 
        docter.clearSymptoms();

        System.out.println("\nTake care!");

        scanner.close();
    } catch (FileNotFoundException e) {
        System.out.println("The file could not be found: " + e.getMessage());
    }
}
}