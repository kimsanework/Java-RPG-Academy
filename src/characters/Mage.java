package characters;

public class Mage extends GameCharacter implements Flyable {

    public Mage(String name) {
        super(name, 80, 1, 45);
    }

    // @Override forteller Java at vi ønsker å erstatte metoden som allerede finnes i foreldreklassen
    @Override
    public void attack() {
        System.out.println(getName() + " casts a powerful fireball for " + getDamage() + " damage!");
    }

    @Override
    public void fly() {
        System.out.println(getName() + " flies through the sky!");
    }
}
