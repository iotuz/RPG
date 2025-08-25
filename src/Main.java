public class Main {
    public static void main(String[] args) {
        Player player = new Player("Hero", 30, 6, 2);

        Enemy giantRat = new Enemy("Giant Rat", 15, 4, 1);
        Enemy goblin = new Enemy("Goblin", 20, 5, 3);

        Combat.startBattle(player, giantRat);

        if (player.isAlive()) {
            Combat.startBattle(player, goblin);
        }
    }
}