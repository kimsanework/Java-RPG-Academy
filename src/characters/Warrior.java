package characters;

public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 150, 1 ,30);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " swings a mighty sword for " + getDamage() + " damage!");
    }
}