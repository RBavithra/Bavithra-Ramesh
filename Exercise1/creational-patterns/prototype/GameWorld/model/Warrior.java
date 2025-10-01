package prototype.GameWorld.model;

public class Warrior extends Character {
    public Warrior() { type = "Warrior"; }

    @Override
    public void display() {
        System.out.println("Cloning a strong Warrior character.");
    }
}
