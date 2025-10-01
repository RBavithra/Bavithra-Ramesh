package prototype.GameWorld.model;

public class Archer extends Character {
    public Archer() { type = "Archer"; }

    @Override
    public void display() {
        System.out.println("Cloning a nimble Archer character.");
    }
}
