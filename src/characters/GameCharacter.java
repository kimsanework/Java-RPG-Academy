package characters;

public class GameCharacter {
    private String name;
    private int health;
    private int level;
    private int damage;

        public String getName() {
            return name;
        }
        public int getHealth() {
            return health;
        }
        public void setHealth(int health) {
            if (health >= 0 && health <= 150) {
                this.health = health;
            }
        }

        public int getDamage() {
            return damage;
        }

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
