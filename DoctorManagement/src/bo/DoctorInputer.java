package bo;

import entity.Doctor;
import utils.Validator;

public class DoctorInputer {

    private Doctor doctor;

    public DoctorInputer() {
        doctor = new Doctor();
    }

    public Doctor inputCode() {
        doctor.setCode(Validator.getString("Enter Code: ", "Invalid!", "[A-Za-z0-9\\s]+").toUpperCase());
        return doctor;
    }

    public Doctor inputInfo() {
        doctor.setName(Validator.getString("Enter Name: ", "Invalid!", "[A-Za-z\\s]+"));
        doctor.setSpecialization(Validator.getString("Enter Specialization: ", "Invalid!", "[A-Za-z\\s]+"));
        doctor.setAvailability(Validator.getInt("Enter Availability: ", "Availability must be >= 0!", "Invalid!", 0, Integer.MAX_VALUE));
        return doctor;
    }

    public Doctor inputUpdate(Doctor oldDoctor) {
        doctor.setCode(oldDoctor.getCode());

        String name = Validator.getString("Enter Name: ", "Invalid!", "[A-Za-z\\s]*");
        doctor.setName(name.trim().isEmpty() ? oldDoctor.getName() : name);

        String specialization = Validator.getString("Enter Specialization: ", "Invalid!", "[A-Za-z\\s]*");
        doctor.setSpecialization(specialization.trim().isEmpty() ? oldDoctor.getSpecialization() : specialization);

        String avail = Validator.getString("Enter Availability: ", "Availability must be >= 0!", "\\d*");
        doctor.setAvailability(avail.isEmpty() ? oldDoctor.getAvailability() : Integer.parseInt(avail));

        return doctor;
    }
}