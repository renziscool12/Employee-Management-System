import java.io.*;

public class EmployeeFile {

    public void saveToFile(EmployeeSystem employeeSystem, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Employee e : employeeSystem.getAllEmployees()) {
                pw.println(e.getEmployeeId() + "," + e.getName() + "," + e.getPosition() + "," + e.getDepartment() + ","
                        + e.getSalary());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile(EmployeeSystem employeeSystem, String filename) {
        File file = new File(filename);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    int employeeId = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String position = parts[2];
                    String department = parts[3];
                    int salary = Integer.parseInt(parts[4]);
                    Employee e = new Employee(employeeId, name, position, department, salary);
                    employeeSystem.addEmployee(e);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
