package prototype.GameWorld.model;

public class Boss extends Character {
    public Boss() { type = "Boss"; }

    @Override
    public void display() {
        System.out.println("Cloning a powerful Boss character.");
    }
}
