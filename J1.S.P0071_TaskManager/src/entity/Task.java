/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author win
 */
public class Task {

    public enum TaskType {
        CODE(1, "Code"),
        TEST(2, "Test"),
        DESIGN(3, "Design"),
        REVIEW(4, "Review");

        private int id;
        private String name;

        // Constructor for the enum
        TaskType(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public static TaskType getTaskTypeByID(int ID) {
            switch (ID) {
                case 1:
                    return CODE;
                case 2:
                    return TEST;
                case 3:
                    return DESIGN;
                case 4:
                    return REVIEW;
                default:
                    throw new AssertionError();
            }
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }
    private int id;
    private TaskType taskType;
    private String requirementName;
    private Date date;
    private double planFrom;
    private double planTo;
    private String assign;
    private String reviewer;

    public Task() {
    }

    public Task(int id, TaskType taskType, String requirementName, Date date, double planFrom, double planTo, String assign, String reviewer) {
        this.id = id;
        this.taskType = taskType;
        this.requirementName = requirementName;
        this.date = date;
        this.planFrom = planFrom;
        this.planTo = planTo;
        this.assign = assign;
        this.reviewer = reviewer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskType taskType) {
        this.taskType = taskType;
    }

    public String getRequirementName() {
        return requirementName;
    }

    public void setRequirementName(String requirementName) {
        this.requirementName = requirementName;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getPlanFrom() {
        return planFrom;
    }

    public void setPlanFrom(double planFrom) {
        this.planFrom = planFrom;
    }

    public double getPlanTo() {
        return planTo;
    }

    public void setPlanTo(double planTo) {
        this.planTo = planTo;
    }

    public String getAssign() {
        return assign;
    }

    public void setAssign(String assign) {
        this.assign = assign;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        return String.format("Task(%d,%s,%s,%s,%.1f,%s,%s)\n",
                getId(),
                getRequirementName(),
                getTaskType().getName(),
                dateFormat.format(getDate()),
                getPlanTo() - getPlanFrom(),
                getAssign(),
                getReviewer()
        );
    }
}
