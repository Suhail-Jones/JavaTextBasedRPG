public class Weapon extends Item{
    private double damage;
    public Weapon(String type, String name, double damage) {
        super(type, name);
        this.damage = damage;
    }

    public double getDamage() {
        return damage;
    }
}
