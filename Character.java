public class Character {
    private String name;
    private double maxHealth;
    private double curHealth;
    private double baseDamage;
    private double damage;
    private double weaponDamage;

    public Character(String name, double maxHealth, double curHealth, double baseDamage)
    {
        this.name = name;
        this.maxHealth = maxHealth;
        this.curHealth = curHealth;
        this.baseDamage = baseDamage;
        this.damage = baseDamage;
    }

    public boolean isAlive()
    {
        return curHealth > 0;
    }

    public void takeDamage(Character otherCharacter)
    {
        curHealth -= otherCharacter.getDamage();
    }

    public void attack(Character otherCharacter)
    {
        otherCharacter.takeDamage(this);
        System.out.println(this.name + " did " + this.getDamage() + " damage to " + otherCharacter.getName());
    }

    public double getDamage()
    {
        return damage + weaponDamage;
    }

    public double getCurHealth()
    {
        return curHealth;
    }
    
    public double getMaxHealth()
    {
        return maxHealth;
    }

    public String getName() {
        return name;
    }

    public void setDamage(double extraDamage) {
        this.damage = baseDamage + extraDamage;
    }
    public void setWeaponDamage(double extraDamage){this.weaponDamage = extraDamage;}
    public void increaseDamage(double extraDamage) {
        this.damage += extraDamage;
    }

    public void setMaxHealth(double maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void setCurHealth(double curHealth) {
        this.curHealth = curHealth;
    }

    public void resetHealth()
    {
        this.curHealth = maxHealth;
    }

    public void increaseCurHealth(double extraHealth) {
        this.curHealth += extraHealth;
    }
    public void increaseMaxHealth(double extraHealth) {
        this.maxHealth += extraHealth;
    }
}
