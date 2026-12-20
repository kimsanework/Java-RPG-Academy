package characters;

public class GameCharacter {
    String name;
    int health;
    int level;
    int damage;

        public GameCharacter(String name, int health, int level, int damage) {
            this.name = name;
            this.health = health;
            this.level = level;
            this.damage = damage;
    }
        public void attack() {
            System.out.println(name + " attacks for " + damage + " damage!");
        }

        public void takeDamage(int damageAmount) {
            health = health - damageAmount;

            System.out.println(name + " takes " + damageAmount + " damage!");

            if (health < 0) {
                health = 0;
                System.out.println(name + " has been defeated!\n");
            } else {
                System.out.println(name + " has " + health + " HP remaining.\n");
            }
        }

        public void heal(int healAmount) {
            health = health + healAmount;

            if (health > 100) {
                health = 100;
            }

            System.out.println(name + " heals " + healAmount + "HP!");
            System.out.println(name + " has " + health + " HP remaining.\n");

        }

}
