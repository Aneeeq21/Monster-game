public class Main {
    public static void main(String[] args) {
        // Default monster
        Monster goblin = new Monster(); // type: goblin

        // Hero: 100 HP, 10 attack, 10 defense, 10 healing potions
        Hero barbarian = new Hero("Barb the barbarian", 100, 10, 10, 10);

        // Fight default monster
        String result1 = Battle.fight(barbarian, goblin);
        System.out.println(result1);

        // Custom stronger monster
        Monster orc = new Monster("orc", 50, 8, 15, 15);
        String result2 = Battle.fight(barbarian, orc);
        System.out.println(result2);

        // Another fight with a weak monster
        Monster slime = new Monster("slime", 5, 2, 5, 3);
        String result3 = Battle.fight(barbarian, slime);
        System.out.println(result3);

        // Print final stats
        System.out.println("\n=== Hero Final Stats ===");
        System.out.println("Name: " + barbarian.name);
        System.out.println("Level: " + barbarian.currentLevel);
        System.out.println("XP: " + barbarian.currentXP);
        System.out.println("HP: " + barbarian.hitPointsRemaining + "/" + barbarian.hitPointsMax);
        System.out.println("Healing Potions: " + barbarian.healingPotions);
    }
}