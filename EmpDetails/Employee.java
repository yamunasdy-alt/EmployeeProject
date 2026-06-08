package EmpDetails;

import java.util.Scanner;

class Employee {
    int empId;
    String empName;
    double[] monthlySalary = new double[3];

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Employee ID : ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name : ");
        empName = sc.nextLine();

        System.out.println("Enter 3 Monthly Salaries:");
        for (int i = 0; i < 3; i++) {
            monthlySalary[i] = sc.nextDouble();
        }
    }

    void displayDetails() {
        double total = 0;

        for (int i = 0; i < 3; i++) {
            total += monthlySalary[i];
        }

        double average = total / 3;

        int vowels = 0;
        String nameLower = empName.toLowerCase();

        for (int i = 0; i < nameLower.length(); i++) {
            char ch = nameLower.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                vowels++;
            }
        }

        String reversed = "";
        for (int i = empName.length() - 1; i >= 0; i--) {
            reversed += empName.charAt(i);
        }

        System.out.println("\nEmployee ID : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Total Salary : " + total);
        System.out.println("Average Salary : " + average);
        System.out.println("Number of Vowels : " + vowels);
        System.out.println("Reversed Name : " + reversed);
    }
}
