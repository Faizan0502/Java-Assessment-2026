import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
class Employee {
    int id;
    String name, department;
    double salary;
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}
class EmployeeFileManagement {
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Aamir", "IT", 35000);
        // Store employee data
        try (DataOutputStream out = new DataOutputStream(
                new FileOutputStream("employee.dat"))) {
            out.writeInt(emp.id);
            out.writeUTF(emp.name);
            out.writeUTF(emp.department);
            out.writeDouble(emp.salary);
            System.out.println("Employee data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while writing file: " + e.getMessage());
        }
        // Retrieve employee data
        try (DataInputStream in = new DataInputStream(
                new FileInputStream("employee.dat"))) {
            int id = in.readInt();
            String name = in.readUTF();
            String department = in.readUTF();
            double salary = in.readDouble();
            System.out.println("\nEmployee Details");
            System.out.println("ID = " + id);
            System.out.println("Name = " + name);
            System.out.println("Department = " + department);
            System.out.println("Salary = " + salary);
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}
