import java.util.Scanner;
import java.util.Random;

public class snakewatergun{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] options = {"snake", "water", "gun"};

        System.out.println("🐍💧🔫 Welcome to Snake Water Gun Game!");
        System.out.print("Enter your choice (snake, water, gun): ");

        String user = sc.nextLine().toLowerCase();

        // Validate input
        if (!user.equals("snake") && !user.equals("water") && !user.equals("gun")) {
            System.out.println("❌ Invalid choice!");
            return;
        }

        // Computer choice
        String computer = options[rand.nextInt(3)];

        System.out.println("Computer chose: " + computer);

        // Game logic
        if (user.equals(computer)) {
            System.out.println("🤝 It's a tie!");
        } 
        else if (
            (user.equals("snake") && computer.equals("water")) ||
            (user.equals("water") && computer.equals("gun")) ||
            (user.equals("gun") && computer.equals("snake"))
        ) {
            System.out.println("🎉 You win!");
        } 
        else {
            System.out.println("💻 Computer wins!");
        }

        sc.close();
    }
}
