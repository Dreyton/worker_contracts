package application;

import entities.Department;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the department's name: ");
        String nameDept = sc.nextLine();
        Department department = new Department(nameDept);

        System.out.println("Enter worker data:");
        System.out.print("Name: ");
        String nameWorker = sc.nextLine();
        System.out.print("Level: ");
        String levelWorker = sc.nextLine();
        System.out.print("Base salary: ");
        Double salaryWorker = sc.nextDouble();

        Worker worker = new Worker(nameWorker,
                WorkerLevel.valueOf(levelWorker),
                salaryWorker, department);

        System.out.print("How many contracts to this worker? ");
        int numContracts = sc.nextInt();

        for (int i = 0; i < numContracts; i++) {
            System.out.printf("Enter contract #%d data:\n", (i + 1));
            sc.nextLine();
            System.out.print("Date (DD/MM/YYYY): ");
            String contractData = sc.nextLine();
            System.out.print("Value per hour: ");
            Double valuePerHour = sc.nextDouble();
            System.out.print("Duration (hours): ");
            Integer duration = sc.nextInt();
            worker.addContract(new HourContract(LocalDate.parse(contractData, DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    valuePerHour, duration));
        }

        sc.nextLine();
        System.out.print("\nEnter month and year to calculate income (MM/YYYY): ");
        String monthAndYear = sc.nextLine();
        //String[] splitMonthAndYear = monthAndYear.split("/");
        YearMonth dateIncome = YearMonth.parse(monthAndYear, DateTimeFormatter.ofPattern("MM/yyyy"));
        System.out.println(worker);
        //System.out.printf("Income for %s: %.2f", monthAndYear, worker.income(Integer.parseInt(splitMonthAndYear[1]), Integer.parseInt(splitMonthAndYear[0])));
        System.out.printf("Income for %s: %.2f", monthAndYear, worker.income(dateIncome.getYear(), dateIncome.getMonthValue()));
        sc.close();
    }
}
