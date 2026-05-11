package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Round Robin CPU Scheduler");

        boolean running = true;
        int choice = 0;
        while (running) {
            System.out.println("Please select how many Processes you wish to add: ");
            choice = input.nextInt();
            if (choice <= 0)
                System.out.println("Invalid choice, Please enter a number greater than 0.");
            else
                running = false;
        }
        QueueArray queue = new QueueArray(choice);

        while (choice != 0) {
            System.out.println("Please enter the Timeslice and Arrival Time for your Process: ");
            Process process = new Process(input.nextInt(), input.nextInt());
            queue.enqueue(process);
            choice--;
        }

        int x;
        System.out.println("Please select Preemptive (0) or Non-Preemptive (1): ");
        x = input.nextInt();

        switch (x) {
            case 0:
                System.out.println("You have selected Preemptive.");
                break;


            case 1:
                System.out.println("You have selected Non-Preemptive.");
                break;

            default:
                System.out.println("Invalid selection.");
        }

        System.out.println(queue.peek());

    }
}