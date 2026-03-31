package ClassActivity;

import java.util.ArrayList;

public class Hospital {
    private String hospitalName;
    private static int totalPatients = 0;  //class variable
    public Hospital(String hospitalName) {
    this.hospitalName = hospitalName;
}

    ArrayList<Patient> patients = new ArrayList<>();
    public void admitPatient () {
    totalPatients++;
    patients.add(new Patient("Johnson", 19, "Flu", 1));
}
    public static int getTotalPatients() {
    return totalPatients;
}

}