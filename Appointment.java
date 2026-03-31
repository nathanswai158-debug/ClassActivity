package ClassActivity;

public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private String date;

    public Appointment(Doctor doctor, Patient patient, String date) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }
    public void confirmAppointment (){
        System.out.println("Appointment confirmed on" + date);
    }
        
    }
}
