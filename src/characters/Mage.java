package characters;

public class Mage extends GameCharacter {

    public Mage(String name) {
        super(name, 80, 1, 45);
    }

    @Override
    public void attack() {
        System.out.println(name + " casts a powerful fireball for " + damage + " damage!");
    }
}
