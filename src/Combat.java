import java.util.Random;
import java.util.Scanner;

public class Combat {
    private static Random random = new Random();
    private static Scanner scanner = new Scanner(System.in);

    public static void startBattle(Player player, Enemy enemy) {
        System.out.println("A wild " + enemy.getName() + " appears!");

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n" + player.getName() + " HP: " + player.getHealth());
            System.out.println(enemy.getName() + " HP: " + enemy.getHealth());

            System.out.println("\nChoose an action:");
            System.out.println("1. Attack");
            System.out.println("2. Defend");
            System.out.print("> ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                int damage = calculateDamage(player.getAttack(), enemy.getDefense());
                System.out.println("You attack the " + enemy.getName() + " for " + damage + " damage!");
                enemy.takeDamage(damage);
            } else if (choice.equals("2")) {
                System.out.println("You brace for the next attack!");
                player.defense += 2; // Temporary boost
            } else {
                System.out.println("Invalid choice! You hesitate...");
            }

            if (enemy.isAlive()) {
                int damage = calculateDamage(enemy.getAttack(), player.getDefense());
                System.out.println(enemy.getName() + " attacks you for " + damage + " damage!");
                player.takeDamage(damage);
            }

            if (choice.equals("2")) {
                player.defense -= 2; // Remove temporary boost
            }
        }

        if (player.isAlive()) {
            System.out.println("\nYou defeated the " + enemy.getName() + "!");
        } else {
            System.out.println("\nYou were defeated by the " + enemy.getName() + "...");
        }
    }

    private static int calculateDamage(int attack, int defense) {
        int variance = random.nextInt(3) - 1; // -1 to +1 random variance
        return Math.max(0, attack - defense + variance);
    }
}
