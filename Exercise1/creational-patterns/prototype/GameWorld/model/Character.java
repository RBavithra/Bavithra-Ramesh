package prototype.GameWorld.model;

public abstract class Character implements Cloneable {
    private String id;
    protected String type;

    public abstract void display();

    public String getType() { return type; }
    public void setId(String id) { this.id = id; }
    public String getId() { return id; }

    @Override
    public Object clone() {
        try { return super.clone(); }
        catch (CloneNotSupportedException e) { e.printStackTrace(); return null; }
    }
}
