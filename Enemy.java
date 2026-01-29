import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Enemy extends Character{
    private double xp;
    private Item loot;
    private ArrayList<Item> items = new ArrayList<>();
    Random random = new Random();

    public Enemy(String name, double maxHealth, double curHealth, double baseDamage, double xp) {
        super(name, maxHealth, curHealth, baseDamage);
        this.xp = xp;

        Utility healthPotion = new Utility("Utility", "3HP Health Potion", 0);
        Utility powerPotion = new Utility("Utility", "2DMG Power Potion", 1);
        Weapon baseballBat = new Weapon("Weapon", "1DMG Baseball Bat", 1);
        Weapon sword = new Weapon("Weapon", "3DMG Sword", 3);
        Weapon chainsaw = new Weapon("Weapon", "7DMG Chainsaw", 7);
        Weapon ak47 = new Weapon("Weapon", "10DMG AK47", 10);
        Weapon rpg = new Weapon("Weapon", "20DMG RPG", 20);
        items.add(healthPotion);
        items.add(powerPotion);
        items.add(healthPotion);
        items.add(powerPotion);
        items.add(healthPotion);
        items.add(healthPotion);
        items.add(powerPotion);
        items.add(baseballBat);
        items.add(baseballBat);
        items.add(baseballBat);
        items.add(sword);
        items.add(sword);
        items.add(sword);
        items.add(chainsaw);
        items.add(chainsaw);
        items.add(ak47);
        items.add(ak47);
        items.add(rpg);

        int randomIndex = random.nextInt(items.size());
        loot = items.get(randomIndex);
    }

    public double getXp() {
        return xp;
    }

    public Item getLoot() {
        if(getName() == "Boss")
        {
            Item won = new Item("Won", "Won");
            return won;
        }
        return loot;
    }

    public void bossInteraction(Player player, Game game)
    {
        System.out.println(player.getName() + " has encountered the Boss.");
        boolean inBattle = true;
        while(inBattle)
        {
            String playerChoice = player.chooseBossAction();
            if(playerChoice.equals(("Run")))
            {
                System.out.println(player.getName() + " successfully ran away.");
                inBattle = false;
            }
            else if(playerChoice.equals("Attack"))
            {
                player.attack(this);
                this.attack(player);
                System.out.println();
                if(this.isAlive() || !player.isAlive())
                {
                    if(player.isAlive())
                    {
                        System.out.println(player.getName() + " has " + player.getCurHealth() + " health left.");
                        System.out.println(this.getName() + " has " + this.getCurHealth() + " health left.");
                        System.out.println();
                    }
                    else
                    {
                        System.out.println(player.getName() + " has died.");
                        game.dead = true;
                        inBattle = false;
                    }
                }
                else
                {
                    System.out.println(this.getName() + " has been slain.");
                    inBattle = false;
                    game.won = true;
                }
            }
            else if(playerChoice.equals("Select Item/Weapon"))
            {
                Scanner scanner = new Scanner(System.in);
                player.printInventory();
                System.out.print("Enter index of desired item: ");
                int index = scanner.nextInt();
                player.selectItem(index);
            }
            else System.out.println("Invalid Input. Choose Number.");
        }


    }


}

