/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import bo.ManagerSalaryHistory;
import bo.ManagerWorker;
import bo.WorkerInputer;
import entity.SalaryHistory;
import entity.Worker;
import java.util.Date;
import utils.Validator;

/**
 *
 * @author win
 */
public class Controller {

    private ManagerSalaryHistory salaryHistory;
    private ManagerWorker workers;
    private WorkerInputer inputer;

    public Controller() {
        this.salaryHistory = new ManagerSalaryHistory();
        this.workers = new ManagerWorker();
    }

    public void addWorker() throws Exception {
        inputer = new WorkerInputer();
        Worker worker = inputer.input();
        workers.add(worker);
    }

    public SalaryHistory upSalary() throws Exception {
        if (workers.getList().isEmpty()) {
            throw new Exception("List is empty!");
        }
        String code = Validator.getString("Enter id: ", "Invalid!", "[Ww]\\d+");
        double amount = Validator.getDouble("Enter Salary: ", "salary must be > 0", "Invalid!",
                Double.MIN_VALUE, Double.MAX_VALUE);
        Worker worker = workers.changeSalary(SalaryHistory.SalaryStatus.UP, code, amount);
        SalaryHistory newHistory = new SalaryHistory(worker,worker.getSalary(),
                SalaryHistory.SalaryStatus.UP, new Date());
        if (salaryHistory.addSalaryHistory(newHistory)) {
            return newHistory;
        }
        throw new Exception("Can not up salary");
    }

    public SalaryHistory downSalary() throws Exception {
        if (workers.getList().isEmpty()) {
            throw new Exception("List is empty!");
        }
        String code = Validator.getString("Enter id: ", "Invalid!", "[Ww]\\d+");
        double amount = Validator.getDouble("Enter Salary: ", "salary must be > 0", "Invalid!", Double.MIN_VALUE, Double.MAX_VALUE);
        Worker worker = workers.changeSalary(SalaryHistory.SalaryStatus.DOWN, code, amount);
                SalaryHistory newHistory = new SalaryHistory(worker,worker.getSalary(), SalaryHistory.SalaryStatus.DOWN, new Date());
        if (salaryHistory.addSalaryHistory(newHistory)) {
            return newHistory;
        }
        throw new Exception("Can not down salary");
    }

    public void showHistorySalary() throws Exception {
        String result = salaryHistory.toString();
        if (result == null) {
            throw new Exception("History Salary is empty");
        }
        System.out.println(result);
    }
}
