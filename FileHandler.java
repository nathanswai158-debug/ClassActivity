package ClassActivity;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.File;

public class FileHandler {
public static void savePatientData(Patient patient) {
    try{
        File f1 = new File("patient_data.txt");
    System.out.println("New file: " + f1.getName());}
    
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("patient_data.txt", true))) {
        writer.write("Name: " + patient.name + ", Age: " + patient.age + ", Illness: " + patient.illness + ", Patient ID: " + patient.patientID);
        writer.newLine();
    } catch (Exception e) {
        System.out.println("Error saving patient data: " + e.getMessage());
    }
}
}