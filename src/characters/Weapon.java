package characters;

public class Weapon {

    // private beskytter feltene
    private String name;
    private int damage;

    // Konstruktøren oppretter våpenet
    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }
    // Getters lar oss hente informasjon
    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }
}
