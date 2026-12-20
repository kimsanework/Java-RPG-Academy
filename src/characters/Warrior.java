package characters;

public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 150, 1 ,30);
        // Oppretter Warrior sitt eget våpen når karakteren opprettes
        this.weapon = new Weapon("Battle Axe", 45);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " attacks with " + weapon.getName() + " for " + weapon.getDamage() + " damage!");
    }

    // Warrior-objekt kan holde referanse til et Weapon-objekt
    private Weapon weapon;

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

}