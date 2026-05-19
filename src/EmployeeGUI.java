import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeeGUI extends JFrame {
    private JTextField employeeIdField, nameField, positionField, departmentField, salaryField;
    private JButton addButton, updateButton, deleteButton;
    private DefaultTableModel model = new DefaultTableModel();
    private JTable table = new JTable(model);
    private EmployeeSystem system;
    private EmployeeFile employeeFile;

    public EmployeeGUI() {
        setTitle("Employee System Management");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        final String[] column = { "Employee ID", "Name", "Position", "Department", "Salary" };
        model.setColumnIdentifiers(column);

        setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        system = new EmployeeSystem();
        employeeFile = new EmployeeFile();
        employeeFile.loadFromFile(system, "employees.txt");
        refreshTable();

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));

        employeeIdField = new JTextField(5);
        nameField = new JTextField(10);
        positionField = new JTextField(10);
        departmentField = new JTextField(10);
        salaryField = new JTextField(5);

        JPanel employeeIdPanel = new JPanel();
        employeeIdPanel.setLayout(new BoxLayout(employeeIdPanel, BoxLayout.Y_AXIS));
        employeeIdPanel.add(new JLabel("Employee ID:"));
        employeeIdPanel.add(employeeIdField);

        panel.add(employeeIdPanel);

        JPanel namePanel = new JPanel();
        namePanel.setLayout(new BoxLayout(namePanel, BoxLayout.Y_AXIS));
        namePanel.add(new JLabel("Name:"));
        namePanel.add(nameField);

        panel.add(namePanel);

        JPanel positionPanel = new JPanel();
        positionPanel.setLayout(new BoxLayout(positionPanel, BoxLayout.Y_AXIS));
        positionPanel.add(new JLabel("Position:"));
        positionPanel.add(positionField);

        panel.add(positionPanel);

        JPanel departmentPanel = new JPanel();
        departmentPanel.setLayout(new BoxLayout(departmentPanel, BoxLayout.Y_AXIS));
        departmentPanel.add(new JLabel("Department:"));
        departmentPanel.add(departmentField);

        panel.add(departmentPanel);

        JPanel salaryPanel = new JPanel();
        salaryPanel.setLayout(new BoxLayout(salaryPanel, BoxLayout.Y_AXIS));
        salaryPanel.add(new JLabel("Salary:"));
        salaryPanel.add(salaryField);

        panel.add(salaryPanel);

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);

        add(panel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String employeeIdText = employeeIdField.getText();
            String name = nameField.getText();
            String position = positionField.getText();
            String department = departmentField.getText();
            String salaryText = salaryField.getText();

            if (employeeIdText.isEmpty() || name.isEmpty() || position.isEmpty() || department.isEmpty()
                    || salaryText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int employeeId, salary;
            try {
                employeeId = Integer.parseInt(employeeIdText);
                salary = Integer.parseInt(salaryText);

                if (employeeId <= 0 || salary < 0) {
                    JOptionPane.showMessageDialog(this, "Employee ID must be positive and Salary cannot be negative.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Employee ID and Salary must be numbers.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Employee employee = new Employee(employeeId, name, position, department, salary);
            system.addEmployee(employee);
            employeeFile.saveToFile(system, "employees.txt");
            refreshTable();
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();

            if (row != -1) {
                employeeIdField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                positionField.setText(model.getValueAt(row, 2).toString());
                departmentField.setText(model.getValueAt(row, 3).toString());
                salaryField.setText(model.getValueAt(row, 4).toString());
            }
        });
        ;

        updateButton.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row != -1) {
                int employeeId = Integer.parseInt(employeeIdField.getText());
                int salary = Integer.parseInt(salaryField.getText());
                String name = nameField.getText();
                String position = positionField.getText();
                String department = departmentField.getText();

                Employee updatedEmployee = new Employee(employeeId, name, position, department, salary);
                system.updateEmployee(row, updatedEmployee);
                refreshTable();
                employeeFile.saveToFile(system, "employees.txt");
            } else {
                JOptionPane.showMessageDialog(this, "Please select an employee to update.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteButton.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row != -1) {
                system.removeEmployee(row);
                refreshTable();
                employeeFile.saveToFile(system, "employees.txt");
            } else {
                JOptionPane.showMessageDialog(this, "Please select an employee to delete.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Employee e : system.getAllEmployees()) {
            model.addRow(new Object[] {
                    e.getEmployeeId(),
                    e.getName(),
                    e.getPosition(),
                    e.getDepartment(),
                    e.getSalary()
            });
        }
    }

    public static void main(String[] args) {
        new EmployeeGUI().setVisible(true);
    }

}
