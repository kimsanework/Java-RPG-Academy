import characters.GameCharacter;

public class Main {
    public static void main(String[] args) {
        GameCharacter warrior = new GameCharacter(
                "Arthas", 100, 1, 25
        );
        GameCharacter mage = new GameCharacter(
                "Gandalf", 80, 5, 40
        );
        GameCharacter archer = new GameCharacter(
                "Legolas", 90, 3, 3
        );

        warrior.attack();
        mage.attack();
        archer.attack();

        warrior.takeDamage(300);
        mage.takeDamage(15);

        mage.heal(300);
        archer.heal(5);

    }
}

