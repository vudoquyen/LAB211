/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.Task;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/**
 *
 * @author win
 */
public class ManagerTask {

    private ArrayList<Task> list;
    private int lastId;

    public ManagerTask() {
        list = new ArrayList<>();
    }

    public ArrayList<Task> getList() {
        return list;
    }

    public void setList(ArrayList<Task> list) {
        this.list = list;
    }

    public boolean add(Task newTask) {
        newTask.setId(++lastId);
       return list.add(newTask);
    }

    public Task deleteTaskById(int id) throws Exception {
        int index = getIndexByID(id);
        if (index != -1) {
            return list.remove(index);
        }
        throw new Exception("Task does not exist!");
    }

    private int getIndexByID(int id) {
        for (int index = 0; index < list.size(); index++) {
            if (list.get(index).getId() == id) {
                return index;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        if (list.isEmpty()) {
            return null;
        }
        String str = String.format("%-5s%-15s%-15s%-15s%-15s%-15s%-15s\n",
                "ID", "Name", "Task Type", "Date", "Time", "Assign", "Reviewer");
        for (Task task : list) {
            double time = task.getPlanTo() - task.getPlanFrom();
            str += String.format("%-5d%-15s%-15s%-15s%-15.1f%-15s%-15s\n",
                    task.getId(),
                    task.getRequirementName(),
                    task.getTaskType().getName(),
                    dateFormat.format(task.getDate()),
                    time,
                    task.getAssign(),
                    task.getReviewer()
            );
        }
        return str;
    }

}
