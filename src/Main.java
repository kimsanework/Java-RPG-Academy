import characters.Archer;
import characters.GameCharacter;
import characters.Mage;
import characters.Warrior;
import characters.Flyable;

public class Main {
    public static void main(String[] args) {
        Warrior warrior = new Warrior("Beanman");
        System.out.println(warrior.getHealth());
        warrior.setHealth(100);
        System.out.println(warrior.getHealth());

        GameCharacter[] party = {
                new Warrior("Arthas"),
                new Mage("Gandalf"),
                new Archer("Legolas")
        };

        for (GameCharacter character : party) {
            character.heal(10);
        }

        Flyable[] flyingCharacters = {
                new Mage("Voldemort")
        };

        for (Flyable character : flyingCharacters) {
            character.fly();
        }


        GameCharacter hero = new Mage("Merlin");
        hero.attack();

        Mage mage = new Mage("UrAWizrdHarry");
        mage.fly();

    }

}

