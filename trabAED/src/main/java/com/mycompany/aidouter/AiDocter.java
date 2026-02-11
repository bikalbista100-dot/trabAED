/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aidouter;

import MyCollections.LinkedMap;
import MyCollections.linkedlists.SinglyLinkedList;
import java.util.*;



public class AiDocter {
 private LinkedMap<String, SinglyLinkedList<String>> associatedIllnesses;
 private SinglyLinkedList<String> patientSymptoms;
   public AiDocter(){
       associatedIllnesses = new LinkedMap<>();
        patientSymptoms = new SinglyLinkedList<>();  //constructor
   }
   
   public void readFile(Scanner data){ 
        while (data.hasNextLine()) {
            String line = data.nextLine();
            String[] parts = line.split(":"); // Splitting line at ':'
            if (parts.length == 2) { 
    String illness = parts[0].trim(); //  trim() throw the whitespace 
    String[] symptoms = parts[1].split(",");
    SinglyLinkedList<String> symptomList = new SinglyLinkedList<>();
    
    for (String symptom : symptoms) {
        symptomList.addLast(symptom.trim()); // throw the whitespace trim()
    }
    associatedIllnesses.put(illness, symptomList);
} else {
    System.out.println("Invalid line format in file: " + line);
}
 } 
   }
    
   public void ShowSymptomsList(){  
System.out.println("\nThe possible symptoms are:");

    // LinkedMap to store unique symptoms
    LinkedMap<String, String> uniqueSymptoms = new LinkedMap<>();
    SinglyLinkedList<String> illnessSymptoms;

    // Iterate through all illnesses
    for (String illness : associatedIllnesses.keySet()) {
        illnessSymptoms = associatedIllnesses.get(illness); // Get the symptoms for the illness

        for (String symptom : illnessSymptoms) {  
            boolean exists = false;
            for (String key : uniqueSymptoms.keySet()) {
                if (key.equals(symptom)) {
                    exists = true;
                    break;
                }
            }

            // Add to LinkedMap only if it does not exist
            if (!exists) {
                uniqueSymptoms.put(symptom, symptom);
            }
        }
    }

 
    for (String symptom : uniqueSymptoms.keySet()) {
        System.out.print("{" + symptom + "} ");
    }
    System.out.println();
   }

   public String patientSymptoms(){ 
   Scanner input = new Scanner(System.in);

    while (true) {
       
        System.out.println("\nThe possible symptoms are:");
        LinkedMap<String, String> uniqueSymptoms = new LinkedMap<>();
        
        // Extract unique symptoms for display
        for (String illness : associatedIllnesses.keySet()) {
            SinglyLinkedList<String> symptoms = associatedIllnesses.get(illness);
            for (String symptom : symptoms) {
                boolean exists = false;
                for (String key : uniqueSymptoms.keySet()) {
                    if (key.equals(symptom)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    uniqueSymptoms.put(symptom, symptom);
                }
            }
        }

        // Print  symptoms
        for (String symptom : uniqueSymptoms.keySet()) {
            System.out.print("{" + symptom + "} ");
        }
        System.out.println();

       
        System.out.print("Enter a symptom or 'done' if you are finished:");
        String symptom = input.nextLine().trim();

        if (symptom.equalsIgnoreCase("done")) {
            break;
        }

        patientSymptoms.addLast(symptom);
    }

    return "Patient symptoms recorded.";
   }
   
   public void clearSymptoms(){  
   patientSymptoms = new SinglyLinkedList<>(); // Reset the linked list
   }
   
   public void showDisease(int nSintoms){
           System.out.println("\nPossible illnesses that match at least " + nSintoms + " symptoms are:");
    boolean found = false;

    for (String illness : associatedIllnesses.keySet()) {
        SinglyLinkedList<String> symptoms = associatedIllnesses.get(illness);
        int matchCount = 0;

        for (String patientSymptom : patientSymptoms) {
            for (String illnessSymptom : symptoms) {
                if (patientSymptom.equalsIgnoreCase(illnessSymptom)) {
                    matchCount++;
                    break;
                }
            }
        }

        if (matchCount >= nSintoms) {
            System.out.println("Disease: " + illness + " matches " + matchCount + " symptoms");
            found = true;
        }
    }

    if (!found) {
        System.out.println("None!");
    }
   }
   
   public void getSymptoms(){
    if (patientSymptoms.isEmpty()) {
        System.out.println("The patient symptoms are: None!");
    } else {
        System.out.print("\nThe patients symptoms are: ");
        for (String symptom : patientSymptoms) {
            System.out.print(symptom + ", ");
        }
        System.out.println();
    }
   }
   
   @Override
   public String toString(){
   return "AiDoutor instance with " + associatedIllnesses.size() + " illnesses and " + patientSymptoms.size() + " symptoms.";
   }
}
   
