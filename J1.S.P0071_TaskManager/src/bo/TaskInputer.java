/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.Task;
import entity.Task.TaskType;
import utils.Validator;

/**
 *
 * @author win
 */
public class TaskInputer {
    
    private Task task;
    
    public TaskInputer() {
        task = new Task();
    }
    
    public Task input() {
        task.setRequirementName(Validator.getString("Requirement Name: ",
                "Invalid!", "[A-Za-z0-9\\s]+"));
        task.setTaskType(TaskType.getTaskTypeByID(Validator.getInt("Please enter 1->4\n"
                + "ID  Name\n"
                + "1.Code\n"
                + "2.Test\n"
                + "3.Design\n"
                + "4.Review \n"
                + "Enter your choice: ", "Just be 1->4", "Invalid!", 1, 4)));
        task.setDate(Validator.getDate("Date: ",
                "Invalid! Format dd-mm-yyyy", "dd-MM-yyyy"));
        task.setPlanFrom(Validator.getDouble("From:",
                "Just be between form 8 -> 17.0",
                "Please enter real number!",
                8, 17));
        task.setPlanTo(Validator.getDouble("To:",
                "Just be large than plan From and less than 17.5",
                "Please enter real number!", task.getPlanFrom() + 0.5, 17.5));
        task.setAssign(Validator.getString("Assignee: ",
                "Invalid!", "[A-Za-z0-9\\s]+"));
        task.setReviewer(Validator.getString("Reviewer: ",
                "Invalid!", "[A-Za-z0-9\\s]+"));
        return task;
    }
    
}
