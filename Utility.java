public class Utility extends Item{
    private int boostNum;

    public Utility(String type, String name, int boostNum) {
        super(type, name);
        this.boostNum = boostNum;
    }

    public void use(Player player)
    {
        if(boostNum == 0) player.increaseCurHealth(3);
        else if(boostNum == 1) player.increaseDamage(2);
    }
}
