package characters;

public abstract class GameCharacter {
    // Instansevariabler (fields) som lagrer tilstanden til hvert GameCharacter-objekt.
    // Tilstand (state) beskriver informasjon et objekt har akkurat nå
    private String name;
    private int health;
    private int level;
    private int damage;

        // Konstruktuør som initialiserer et nytt GameCharacter-objekt med startverdier
        public GameCharacter(String name, int health, int level, int damage) {
            this.name = name;
            this.health = health;
            this.level = level;
            this.damage = damage;
    }

        // Getters leser informasjon (henter fra privat felt)
        // Getters returnerer verdien
        public String getName() {
            return name;
        }
        public int getDamage() {
            return damage;
        }
        public int getHealth() {
            return health;
        }

        // Setters endrer verdien i et privat felt
        // Setters kontrollerer om en ny verdi er gyldig før den lagres
        // (Dette er kjernen i encapsulation)
        public void setHealth(int health) {
            if (health >= 0 && health <= 150) {
                this.health = health;
            }
        }

        // Reduserer karakterens helse basert på mottatt skade
        // Sjekker om karakteren er beseiret, og setter i så fall helsen til 0
        public void takeDamage(int damageAmount) {
            health = health - damageAmount;
            System.out.println(name + " takes " + damageAmount + " damage!");
            if (health < 0) {
                health = 0;
                System.out.println(name + " has been defeated!\n");
            } else {
                System.out.println(name + " has " + health + " HP remaining.\n");
            }
        }

        // Øker karakterens helse med angitt mengde
        // Sørger for at helsen ikke overstiger maksimalverdien (foreløpig 100)
        public void heal(int healAmount) {
            health = health + healAmount;
            if (health > 100) {
                health = 100;
            }
            System.out.println(name + " heals " + healAmount + "HP!");
            System.out.println(name + " has " + health + " HP remaining.\n");

        }
        // Abstrakt angrepsmetode som må implementeres av konkrete underklasser
        // Hver karaktertype kan definere sin egen angrepslogikk
        public abstract void attack();

}
