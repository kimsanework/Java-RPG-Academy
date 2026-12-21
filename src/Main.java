import characters.GameCharacter;
import characters.Archer;
import characters.Mage;
import characters.Warrior;
import characters.Flyable;
import characters.Weapon;


public class Main {
    public static void main(String[] args) {
        /*
        GameCharacter[] party = {
                new Warrior("Arthas"),
                new Mage("Gandalf"),
                new Archer("Legolas")
        };

        for (GameCharacter character : party) {
            character.attack();
        }

        Flyable[] flyingCharacters = {
                new Mage("Voldemort")
        };

        for (Flyable character : flyingCharacters) {
            character.fly();
        }

        GameCharacter hero = new Mage("Merlin");
        hero.heal(10);

        Mage mage = new Mage("UrAWizrdHarry");
        mage.fly();
        */

        Warrior warrior = new Warrior("Beanman");
        warrior.attack();
        warrior.removeWeapon(0);
        warrior.attack();

        warrior.addWeapon(new Weapon("Legendary Sword", 75));
        warrior.addWeapon(new Weapon("Silver Dagger", 25));
        warrior.addWeapon(new Weapon("Dragon Slayer", 100));
        warrior.showInventory();
        warrior.removeWeapon(2);
        warrior.removeWeapon(-7);

        //warrior.addWeapon(new Weapon("Silver dagger",25));
        //System.out.println(warrior.getHealth());
        //warrior.setHealth(100);
        //System.out.println(warrior.getHealth());
        //warrior.setWeapon(new Weapon("Legendary Sword", 75));

    }

}

