package characters;

public class Archer extends GameCharacter{

    public Archer(String name) {
        super(name, 100,1,35);
    }

    @Override
    public void attack() {
        System.out.println(name + " fires an arrow for " + damage + " damage!");
    }
}
