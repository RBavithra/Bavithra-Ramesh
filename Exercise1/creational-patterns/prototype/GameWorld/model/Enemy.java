package prototype.GameWorld.model;

public class Enemy extends Character {
    public Enemy() { type = "Enemy Minion"; }

    @Override
    public void display() {
        System.out.println("Cloning a standard enemy minion.");
    }
}
