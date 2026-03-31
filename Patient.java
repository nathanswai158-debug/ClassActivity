package ClassActivity;

import java.util.ArrayList;

class Patient extends Person {
    private String illness;
    private int patientID;

    public Patient(String name, int age, String illness, int patientID) {
        super(name, age);
        this.illness = illness;
        this.patientID = patientID;
    }

    ArrayList<String> patientNames = new ArrayList<>();

    public Patient() {
        super("", 0);
        patientNames.add("James");
        patientNames.add("Janette");
        patientNames.add("Zatana");
    }

    @Override
    public void display (String xString) {
        System.out.println("Patient: " + name);
    }
}