package characters;

public class Archer extends GameCharacter implements Flyable{

    public Archer(String name) {
        super(name, 100,1,35);
        this.weapon = new Weapon("Longbow",30);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " draws the " + weapon.getName() + " and fires an arrow for " + weapon.getDamage() + " damage!");
    }

    @Override
    public void fly() {
        System.out.println(getName() + " flies through the sky!");
    }
    private Weapon weapon;
}
