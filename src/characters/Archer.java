package characters;

public class Archer extends GameCharacter implements Flyable{

    // Constructor - lager en base-archer som automatisk blir equipped med en Longbow
    public Archer(String name) {
        super(name, 100,1,35);
        this.weapon = new Weapon("Longbow",30);
    }

    // Attack metode
    @Override
    public void attack() {
        System.out.println(getName() + " draws the " + weapon.getName() + " and fires an arrow for " + weapon.getDamage() + " damage!");
    }

    // Fly metode
    @Override
    public void fly() {
        System.out.println(getName() + " flies through the sky!");
    }

    // Archer-objektet kan holde en referanse til et annet objekt, et Weapon-objekt
    private Weapon weapon;
}
