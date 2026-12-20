package characters;

public class Mage extends GameCharacter {

    public Mage(String name) {
        super(name, 80, 1, 45);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " casts a powerful fireball for " + getDamage() + " damage!");
    }
}
