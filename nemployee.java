
import java.util.*;

class Employee {
    int employeeId;
    String employeeName;

    void inputEmployee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    void displayEmployee() {
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
    }
}

class PartTimeEmployee extends Employee {
    int hoursWork, hourlyRate = 10;

    void inputWorkDetails(int employeeId, String employeeName, int hoursWork) {
        super.inputEmployee(employeeId, employeeName);
        this.hoursWork = hoursWork;
    }

    void calculatePay() {
        int pay = hoursWork * hourlyRate;
        super.displayEmployee();
        System.out.println("Total Pay of " + employeeId + " : " + pay);
    }
}

class one {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of employees : ");
        int n = sc.nextInt();
        sc.nextLine();

        PartTimeEmployee obj[] = new PartTimeEmployee[n];

        // Input details of N employees
        for(int i = 0; i < n; i++) {

            obj[i] = new PartTimeEmployee();

            System.out.println("\nEnter Employee ID : ");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name : ");
            String empName = sc.nextLine();

            System.out.println("Enter " + empName + " hour's work : ");
            int empWork = sc.nextInt();

            obj[i].inputWorkDetails(empId, empName, empWork);
        }

        // Display details of all employees
        System.out.println("\n----- Employee Details -----");

        for(int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));
            obj[i].calculatePay();
        }

        sc.close();
    }
}
