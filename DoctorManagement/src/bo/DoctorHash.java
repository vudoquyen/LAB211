package bo;

import entity.Doctor;
import java.util.HashMap;

public class DoctorHash {

    private HashMap<String, Doctor> map;

    public DoctorHash() {
        this.map = new HashMap<>();
    }

    public HashMap<String, Doctor> getMap() {
        return map;
    }

    public void setMap(HashMap<String, Doctor> map) {
        this.map = map;
    }

    public Doctor getDoctor(String code) throws Exception {
        if (map == null) {
            throw new Exception("Database does not exist");
        }
        return map.get(code.toUpperCase());
    }

    public boolean checkAvailability(int availability) {
        return availability >= 0;
    }

    public boolean addDoctor(Doctor doctor) throws Exception {
        if (map == null) {
            throw new Exception("Database does not exist");
        }
        if (doctor == null) {
            throw new Exception("Data does not exist");
        }
        if (!checkAvailability(doctor.getAvailability())) {
            throw new Exception("Availability must be >= 0");
        }
        String key = doctor.getCode().toUpperCase();
        if (map.containsKey(key)) {
            throw new Exception("Doctor code [" + doctor.getCode() + "] is duplicate");
        }
        map.put(key, doctor);
        return true;
    }

    public boolean updateDoctor(Doctor doctor) throws Exception {
        if (map == null) {
            throw new Exception("Database does not exist");
        }
        if (doctor == null) {
            throw new Exception("Data doesn't exist");
        }
        if (!checkAvailability(doctor.getAvailability())) {
            throw new Exception("Availability must be >= 0");
        }
        String key = doctor.getCode().toUpperCase();
        if (!map.containsKey(key)) {
            throw new Exception("Doctor code doesn't exist");
        }
        map.put(key, doctor);
        return true;
    }

    public boolean deleteDoctor(Doctor doctor) throws Exception {
        if (map == null) {
            throw new Exception("Database does not exist");
        }
        if (doctor == null) {
            throw new Exception("Data doesn't exist");
        }
        String key = doctor.getCode().toUpperCase();
        if (!map.containsKey(key)) {
            throw new Exception("Doctor code doesn't exist");
        }
        map.remove(key);
        return true;
    }

    public HashMap<String, Doctor> searchDoctor(String input) throws Exception {
        if (map == null) {
            throw new Exception("Database does not exist");
        }
        HashMap<String, Doctor> result = new HashMap<>();
        String keyword = input.toLowerCase();
        for (Doctor doctor : map.values()) {
            if (doctor.getCode().toLowerCase().contains(keyword)
                    || doctor.getName().toLowerCase().contains(keyword)
                    || doctor.getSpecialization().toLowerCase().contains(keyword)
                    || String.valueOf(doctor.getAvailability()).contains(keyword)) {
                result.put(doctor.getCode().toUpperCase(), doctor);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        if (map == null || map.isEmpty()) {
            return null;
        }
        StringBuilder str = new StringBuilder();
        str.append(String.format("%-10s%-20s%-20s%-12s\n", "Code", "Name", "Specialization", "Availability"));
        for (Doctor doctor : map.values()) {
            str.append(String.format("%-10s%-20s%-20s%-12d\n",
                    doctor.getCode(),
                    doctor.getName(),
                    doctor.getSpecialization(),
                    doctor.getAvailability()));
        }
        return str.toString();
    }
}