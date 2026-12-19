package studyplanner;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskList list = new TaskList();
        Scanner in = new Scanner(System.in);

        System.out.println("Study Planner");
        System.out.println("Commands: add <title>, list, done <number>, quit");

        while (true) {
            System.out.print("> ");
            if (!in.hasNextLine()) {
                break;
            }
            String line = in.nextLine().trim();

            if (line.equals("quit")) {
                break;
            } else if (line.startsWith("add ")) {
                list.add(line.substring(4));
                System.out.println("Added.");
            } else if (line.startsWith("done ")) {
                try {
                    int number = Integer.parseInt(line.substring(5).trim());
                    System.out.println(list.markDone(number) ? "Marked as done." : "No such task.");
                } catch (NumberFormatException e) {
                    System.out.println("Please give a task number.");
                }
            } else if (line.equals("list")) {
                List<Task> tasks = list.all();
                if (tasks.isEmpty()) {
                    System.out.println("No tasks yet.");
                }
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            } else {
                System.out.println("Unknown command.");
            }
        }
        System.out.println("Bye!");
    }
}
