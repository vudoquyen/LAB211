/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo;

import entity.SalaryHistory;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author win
 */
public class ManagerSalaryHistory implements Serializable {

    private List<SalaryHistory> list;

    public ManagerSalaryHistory() {
        this.list = new ArrayList<>();
    }

    public List<SalaryHistory> getList() {
        return list;
    }

    public void setList(List<SalaryHistory> list) {
        this.list = list;
    }

    private boolean isExisted(SalaryHistory history) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).toString().equalsIgnoreCase(history.toString())) {
                return true;
            }
        }
        return false;
    }

    public boolean addSalaryHistory(SalaryHistory history) throws Exception {
        if (isExisted(history)) {
            throw new Exception("This record history is existed!!!");
        }
        list.add(history);
        return true;
    }

    private void sortByID() {
        Collections.sort(list);
    }

    @Override
    public String toString() {
        if (list.isEmpty()) {
            return null;
        }
        sortByID();
        String str = String.format("%7s%10s%10s%10s%10s%15s\n", "Code", "Name", "Age", "Salary", "Status", "Date");
        for (int i = 0; i < list.size(); i++) {
            str += list.get(i);
        }
        return str;
    }
}
