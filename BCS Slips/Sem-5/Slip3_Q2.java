// Define a class patient (patient_name, patient_age, patient_oxy_level,patient_HRCT_report). 
// Create an object of patient. Handle appropriate exception while patient oxygen level less 
// than 95% and HRCT scan report greater than 10, then throw user defined Exception “Patient 
// is Covid Positive(+) and Need to Hospitalized” otherwise display its information.

import java.util.Scanner;

class patient{
    String patient_name;
    int patient_age, patient_oxy_level, patient_HRCT_report;

    public patient(String patient_name, int patient_age, int patient_oxy_level, int patient_HRCT_report){
        this.patient_name = patient_name;
        this.patient_age = patient_age;
        this.patient_oxy_level = patient_oxy_level;
        this.patient_HRCT_report = patient_HRCT_report;
    }

    public void check_patient() throws Exception{
        if(this.patient_oxy_level < 95 && patient_HRCT_report > 10) {
            throw new Exception("Patient is Covid Positive(+) and Need to Hospitalized");
        }

        else{
            System.out.println("Patient Name: "+ patient_name);
            System.out.println("Patient Age: " + patient_age);
            System.out.println("Patient Oxygen Level: "+ patient_oxy_level);
            System.out.println("Patient HRCT Report: " + patient_HRCT_report);
        }
    }

}


public class Slip3_Q2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Detail of Patient: ");
        System.out.println("Name  age  oxyegen_Level   HRCT Report");
        patient p = new patient(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt());
        p.check_patient();

        sc.close();
    }
}

