package characters;
import java.util.ArrayList;

public class Warrior extends GameCharacter {

    // Inventory som kan inneholde flere Weapon-objekter
    private ArrayList<Weapon> inventory = new ArrayList<>();
    private ArrayList<Weapon> equippedWeapon = new ArrayList<>();

    public Warrior(String name) {
        super(name, 150, 1 ,30);
        // Legger Battle Axe inn i inventaret
        inventory.add(new Weapon("Battle Axe", 45));
        equippedWeapon.add(new Weapon("Battle Axe", 45));
    }

    public void addWeapon(Weapon weapon) {
        inventory.add(weapon);
        System.out.println("Weapon added: " + weapon.getName());
        System.out.println("Inventory contains " + inventory.size() + " weapons.");

    }

    public void showInventory() {
        int counter = 1;
        System.out.println("=== " + getName() + "'s Inventory ===");
        for (Weapon weapon : inventory) {
            System.out.println(counter + ". " + weapon.getName() + " - " + weapon.getDamage() + " damage");
        counter++;
        }
    }

    public void removeWeapon(int index) {
        // Java kontrollerer indeksen før den prøver å hente objektet
        if (index >= inventory.size()) {
            System.out.println("You only have " + inventory.size() + " items in your inventory!");
            return;
        }
        if (index < 0) {
            System.out.println("Invalid index!");
            return;
        }

        // inventory.get(index) henter våpenet
        // Weapon weapon = lagrer referansen til våpenet i variabelen weapon.
        Weapon weapon = inventory.get(index);
        inventory.remove(index);
        
        // weapon.getName() funker fortsatt fordi variabelen weapon fortsatt peker på det samme Weapon-objektet.
        // Kun referansen fra inventarlisten er fjernet, ikke selve objektet
        System.out.println("Weapon removed: " + weapon.getName());
        System.out.println("Inventory contains " + inventory.size() + " weapons.");
    }

    @Override
    public void attack() {
        if (inventory.isEmpty()) {
            System.out.println(getName() + " has no weapons to attack with!");
            return;
        }
        Weapon weapon = inventory.get(0);
        System.out.println(getName() + " attacks with " + weapon.getName() + " for " + weapon.getDamage() + " damage!");
    }

}