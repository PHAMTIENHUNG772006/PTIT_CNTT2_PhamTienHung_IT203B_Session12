package Session3.Lession1.Business;

import Session3.Lession1.Model.Patient;

public interface HospitalService {
    boolean addPatient(Patient patient);
    boolean updatePatient(int id ,Patient patient);
    void Discharged();
    void displayAll();
}
