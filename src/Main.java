import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        String input;

        while(true) {
            System.out.println("\n1: Vazifa qo‘shish\n2: Vazifalarni ko‘rish\n3: Chiqish");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                System.out.print("Vazifa: ");
                input = sc.nextLine();
                tasks.add(input);
            } else if(choice == 2) {
                System.out.println("Vazifalar:");
                for(String task : tasks) System.out.println("- " + task);
            } else break;
        }
    }
}