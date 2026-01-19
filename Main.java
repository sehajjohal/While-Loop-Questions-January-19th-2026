import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int score;

        System.out.println("Enter test scores (you can enter -1 to stop):");
        score = scanner.nextInt();

        while (score != -1) {
            System.out.println("You entered: " + score);
            System.out.println("Enter another test score (you can enter -1 to stop):");
            score = scanner.nextInt();
        }

        System.out.println("You entered -1. Program stopped.");
        scanner.close();
    }
}
