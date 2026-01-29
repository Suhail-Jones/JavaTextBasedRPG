import java.util.ArrayList;
import java.util.Scanner;

public class Player extends Character{
    private double xp = 0;
    private int level = 1;
    private ArrayList<Item> inventory = new ArrayList<>();
    private Weapon curWeapon;
    private Scanner scanner = new Scanner(System.in);

    public Player(String name, double maxHealth, double baseDamage, Weapon weapon)
    {
        super(name, maxHealth, maxHealth, baseDamage);
        this.curWeapon = weapon;
    }

    public void pickUp(Item item)
    {
        inventory.add(item);
    }

    public void printInventory()
    {
        int index = 0;
        System.out.println("Index Name");
        for(Item i : inventory)
        {
            System.out.println(index + "     " + i.getName());
            index++;
        }
    }

    public void updateLevel()
    {
        while(xp >= 5)
        {
            level++;
            xp -= 10;
            increaseMaxHealth(3);
            increaseCurHealth(3);
            setDamage(2);
        }
    }

    public int getLevel() {
        return level;
    }

    public void increaseXP(double xp)
    {
        this.xp += xp;
    }

    public void selectItem(int index)
    {
        if(!(index >= 0 && index < inventory.size()))
        {
            System.out.println("Index selection invalid.");
        }
        else
        {
            if(inventory.get(index).getType().equals("Weapon"))
            {
                curWeapon = (Weapon) inventory.get(index);
                setWeaponDamage(curWeapon.getDamage());
            }
            else if(inventory.get(index).getType().equals("Utility"))
            {
                ((Utility) inventory.get(index)).use(this);
                if(getCurHealth() > getMaxHealth())
                {
                    setCurHealth(getMaxHealth());
                }
            }
            System.out.println(super.getName() + " used: " + inventory.get(index).getName() + "\n");
            System.out.println("Current Health: " + getCurHealth() + "/" + getMaxHealth());
            System.out.println("Current Damage: " + getDamage() + "\n");
            if (inventory.get(index).getType().equals("Utility"))
            {
                inventory.remove(index);
            }
        }

    }

    public String chooseAction()
    {
        System.out.println("How does " + super.getName() + " respond? \n 1 Attack \n 2 Select Item/Weapon \n 3 Run \n 4 Teleport to Final Boss");
        int choice = scanner.nextInt();

        if(choice == 1) return "Attack";
        else if(choice == 2) return "Select Item/Weapon";
        else if(choice == 3) return "Run";
        else if(choice == 4) return "Boss";
        else return "None";

    }

    public String chooseBossAction()
    {
        System.out.println("How does " + super.getName() + " respond? \n 1 Attack \n 2 Select Item/Weapon \n 3 Run");
        int choice = scanner.nextInt();

        if(choice == 1) return "Attack";
        else if(choice == 2) return "Select Item/Weapon";
        else if(choice == 3) return "Run";
        else return "None";

    }
}
