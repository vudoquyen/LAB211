/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import bo.ManagerTask;
import bo.TaskInputer;
import entity.Task;
import utils.Validator;

/**
 *
 * @author win
 */
public class Controller {

    private ManagerTask managerTask;
    private TaskInputer inputer;

    public Controller() {
        managerTask = new ManagerTask();
    }

    public ManagerTask getManagerTask() {
        return managerTask;
    }

    public void setManagerTask(ManagerTask managerTask) {
        this.managerTask = managerTask;
    }

    public Task add() throws Exception {
        inputer = new TaskInputer();
        Task task = inputer.input();
         if(managerTask.add(task)){
             return task;
         }
         throw new Exception("Can not add!!!");
    }

    public Task delete() throws Exception {
        int ID = Validator.getInt("Task ID: ", "Invalid!", "Invalid!",
                Integer.MIN_VALUE, Integer.MAX_VALUE);
        return managerTask.deleteTaskById(ID);
    }

    public void show() throws Exception {
        String str= managerTask.toString();
        if(str==null){
            throw new Exception("This list task is empty!");
        }
        System.out.println(str);
    }
}
