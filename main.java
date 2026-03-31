package ClassActivity;

public class main {
    public static void main(String[] args) {
        java.util.List<Patient> patients = FileHandler.loadPatients();
        FileHandler.savePatients(patients);
    }
}
class Innermain_1 {
    // doctor and patient
}
class Innermain {
    // list of patients
}
