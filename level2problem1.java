
import java.util.Scanner;

class level2problem1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int EMPLOYEE_COUNT = 10;

        double[] salaries = new double[EMPLOYEE_COUNT];
        double[] yearsOfService = new double[EMPLOYEE_COUNT];
        double[] bonusAmounts = new double[EMPLOYEE_COUNT];
        double[] newSalaries = new double[EMPLOYEE_COUNT];

        double totalOldSalary = 0, totalNewSalary = 0, totalBonus = 0;

        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");

            System.out.print("Enter Salary: ");
            if (!input.hasNextDouble()) { System.err.println("Invalid Salary!"); input.next(); i--; continue; }
            double salary = input.nextDouble();
            if (salary <= 0) { System.err.println("Salary must be positive!"); i--; continue; }

            System.out.print("Enter Years of Service: ");
            if (!input.hasNextDouble()) { System.err.println("Invalid Years!"); input.next(); i--; continue; }
            double years = input.nextDouble();
            if (years < 0) { System.err.println("Years must be non-negative!"); i--; continue; }

            salaries[i] = salary;
            yearsOfService[i] = years;

            double bonus = (years > 5) ? salary * 0.05 : salary * 0.02;
            bonusAmounts[i] = bonus;
            newSalaries[i] = salary + bonus;

            totalOldSalary += salary;
            totalNewSalary += newSalaries[i];
            totalBonus += bonus;
        }

        System.out.println("\n--- Salary & Bonus Details ---");
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.println("Employee " + (i + 1) + ": Old Salary = " + salaries[i] +
                               ", Bonus = " + bonusAmounts[i] +
                               ", New Salary = " + newSalaries[i]);
        }
        System.out.println("\nTotal Old Salary = " + totalOldSalary);
        System.out.println("Total Bonus Payout = " + totalBonus);
        System.out.println("Total New Salary = " + totalNewSalary);

        input.close();
    }
}

