/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ui;

import controller.Controller;
import entity.SalaryHistory;
import entity.Worker;
import utils.Validator;

/**
 *
 * @author win
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Controller control = new Controller();
        do {
            int choice = Validator.getInt("======== Worker Management =========\n"
                    + "1.	Add Worker\n"
                    + "2.	Up salary\n"
                    + "3.	Down salary\n"
                    + "4.	Display Information salary\n"
                    + "5.	Exit\nEnter your choice: ", "Just be 1-> 5", "Invalid!", 1, 5);
            switch (choice) {
                case 1:
                    try {
                        System.out.println("--------- Add Worker ----------");
                        control.addWorker();
                        System.out.println("Add success!!");
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("------- Up/Down Salary --------");
                        SalaryHistory workerUp = control.upSalary();
                        System.out.println("Up salary success:");
                        System.out.println(workerUp);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.println("------- Up/Down Salary --------");
                        SalaryHistory workerDown = control.downSalary();
                        System.out.println("Down salary success:");
                        System.out.println(workerDown);
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.println("--------------------Display Information Salary-----------------------");
                        control.showHistorySalary();
                        System.out.println("Display success!!");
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
