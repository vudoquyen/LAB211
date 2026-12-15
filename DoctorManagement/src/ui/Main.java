package ui;

import controller.Controller;
import entity.Doctor;
import utils.Validator;

public class Main {

    public static void main(String[] args) {
        Controller control = new Controller();
        do {
            int choice = Validator.getInt(
                    "========= Doctor Management ==========\n"
                    + "1. Add Doctor\n"
                    + "2. Update Doctor\n"
                    + "3. Delete Doctor\n"
                    + "4. Search Doctor\n"
                    + "5. Exit\n"
                    + "Enter your choice: ",
                    "Just be 1->5", "Invalid!", 1, 5);
            switch (choice) {
                case 1:
                    try {
                        System.out.println("--------- Add Doctor ----------");
                        Doctor added = control.add();
                        System.out.println("Add success:");
                        System.out.println(added);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("--------- Update Doctor -------");
                        Doctor updated = control.update();
                        System.out.println("Update success:");
                        System.out.println(updated);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.println("--------- Delete Doctor -------");
                        Doctor deleted = control.delete();
                        System.out.println("Delete success:");
                        System.out.println(deleted);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.println("--------- Search Doctor --------");
                        System.out.println("--------- Result ------------");
                        control.search();
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 5:
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}