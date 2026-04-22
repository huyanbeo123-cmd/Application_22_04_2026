/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package applicationpracticefour;

/**
 *
 * @author OS
 */
import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Calculate rectangle area");
            System.out.println("2. Calculate taxi fare");
            System.out.println("3. Basic calculator");
            System.out.println("4. Solve linear equation");
            System.out.println("5. Find largest of three numbers");
            System.out.println("6. Print number of days in a month");
            System.out.println("7. Sort three numbers in ascending order");
            System.out.println("8. Check prime number");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    new RectangleArea().run();
                    break;
                case 2:
                    new TaxiCalculator().run();
                    break;
                case 3:
                    new BasicCalculator().run();
                    break;
                case 4:
                    new LinearEquationSolver().run();
                    break;
                case 5:
                    new MaxOfThreeNumbers().run();
                    break;
                case 6:
                    new DaysInMonth().run();
                    break;
                case 7:
                    new SortThreeNumbers().run();
                    break;
                case 8:
                    new PrimeNumberChecker().run();
                    break;
                case 0:
                    System.out.println("Program ended.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
