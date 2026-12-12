package carWash;

import java.util.ArrayList;

public class UserManagement {

    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public Employee searchEmployee(int user_id) {
        for (Employee emp : employees) {
            if (emp.getId() == user_id) {
                return emp;
            }
        }
        return null;
    }

    public boolean deleteEmployee(int user_id) {
        Employee emp = searchEmployee(user_id);
        if (emp != null) {
            employees.remove(emp);
            return true;
        }
        return false;
    }

    public boolean updateEmployee(int user_id, String newname) {
        Employee emp = searchEmployee(user_id);

        if (emp != null) {
            emp.setName(newname);
            return true;
        }
        return false;
    }
}
