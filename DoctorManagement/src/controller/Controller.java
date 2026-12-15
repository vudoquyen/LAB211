package controller;

import bo.DoctorHash;
import bo.DoctorInputer;
import entity.Doctor;
import java.util.HashMap;
import utils.Validator;

public class Controller {

    private DoctorHash doctorHash;
    private DoctorInputer inputer;

    public Controller() {
        doctorHash = new DoctorHash();
    }

     public Doctor add() throws Exception {
        inputer = new DoctorInputer();
        Doctor doctor = inputer.inputCode();
        if (doctorHash.getDoctor(doctor.getCode()) != null) {
            throw new Exception("Doctor code [" + doctor.getCode() + "] is duplicate");
        }
        doctor = inputer.inputInfo();
        if (doctorHash.addDoctor(doctor)) {
            return doctor;
        }
        throw new Exception("Can not add!");
    }

    public Doctor update() throws Exception {
        String code = Validator.getString("Enter Code: ", "Invalid!", "[A-Za-z0-9\\s]+").toUpperCase();
        Doctor oldDoctor = doctorHash.getDoctor(code);
        if (oldDoctor == null) {
            throw new Exception("Doctor code doesn't exist");
        }
        inputer = new DoctorInputer();
        Doctor newDoctor = inputer.inputUpdate(oldDoctor);
        if (doctorHash.updateDoctor(newDoctor)) {
            return newDoctor;
        }
        throw new Exception("Can not update!");
    }

    public Doctor delete() throws Exception {
        String code = Validator.getString("Enter Code: ", "Invalid!", "[A-Za-z0-9\\s]+").toUpperCase();
        Doctor doctor = doctorHash.getDoctor(code);
        if (doctor == null) {
            throw new Exception("Doctor code doesn't exist");
        }
        if (doctorHash.deleteDoctor(doctor)) {
            return doctor;
        }
        throw new Exception("Can not delete!");
    }

    public void search() throws Exception {
        String text = Validator.getString("Enter text: ", "Invalid!", ".*");
        HashMap<String, Doctor> listFound = doctorHash.searchDoctor(text);
        DoctorHash result = new DoctorHash();
        result.setMap(listFound);
        String str = result.toString();
        if (str == null) {
            throw new Exception("Can not found!");
        }
        System.out.println(str);
    }
}