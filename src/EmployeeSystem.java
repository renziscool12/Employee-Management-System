import java.util.*;

public class EmployeeSystem {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public void updateEmployee(int index, Employee updatedEmployee) {
        if (index >= 0 && index < employees.size()) {
            Employee e = employees.get(index);
            e.setEmployeeId(updatedEmployee.getEmployeeId());
            e.setName(updatedEmployee.getName());
            e.setPosition(updatedEmployee.getPosition());
            e.setDepartment(updatedEmployee.getDepartment());
            e.setSalary(updatedEmployee.getSalary());
        }
    }

    public void removeEmployee(int index) {
        if (index >= 0 && index < employees.size()) {
            employees.remove(index);
        }
    }
}
