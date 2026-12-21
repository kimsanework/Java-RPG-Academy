package characters;
import java.util.ArrayList;

public class Warrior extends GameCharacter {

    // Inventory som kan inneholde flere Weapon-objekter
    private ArrayList<Weapon> inventory = new ArrayList<>();

    public Warrior(String name) {
        super(name, 150, 1 ,30);
        // Legger Battle Axe inn i inventaret
        inventory.add(new Weapon("Battle Axe", 45));

        System.out.println(inventory.size());
    }

    @Override
    public void attack() {
        //System.out.println(getName() + " attacks with " + weapon.getName() + " for " + weapon.getDamage() + " damage!");
    }

}