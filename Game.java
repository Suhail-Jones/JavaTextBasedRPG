import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Game {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    private String name;
    private ArrayList<Enemy> enemies = new ArrayList<>();
    Player player;
    boolean won = false;
    boolean dead = false;
    public void createEnemies()
    {
        Enemy snake = new Enemy("Level 1 Snake", 4, 4, 2, 2);
        Enemy zombie = new Enemy("Level 1 Zombie", 6, 6, 1, 3);
        Enemy skeleton = new Enemy("Level 3 Skeleton", 6, 6, 3, 5);
        Enemy bear = new Enemy("Level 5 Bear", 10, 10, 4, 10);
        Enemy boss = new Enemy("Level 10 Boss", 50, 50, 10, 50);

        enemies.add(snake);
        enemies.add(snake);
        enemies.add(snake);
        enemies.add(snake);
        enemies.add(zombie);
        enemies.add(zombie);
        enemies.add(zombie);
        enemies.add(skeleton);
        enemies.add(skeleton);
        enemies.add(bear);
        enemies.add(boss);

    }

    public Enemy chooseEnemy()
    {
        int randomIndex = random.nextInt(enemies.size()-1);
        return enemies.get(randomIndex);
    }

    public void interaction()
    {
        Enemy enemy = chooseEnemy();
        enemy.resetHealth();
        System.out.println(player.getName() + " has encountered a " + enemy.getName());
        System.out.println(("Player HP: ") + player.getCurHealth());
        System.out.println(("Enemy HP: ") + enemy.getCurHealth() + "\n");

        boolean inBattle = true;
        while(inBattle)
        {
            String playerChoice = player.chooseAction();
            if(playerChoice.equals(("Run")))
            {
                System.out.println(player.getName() + " successfully ran away.");
                inBattle = false;
            }
            else if(playerChoice.equals("Attack"))
            {
                player.attack(enemy);
                if(enemy.isAlive())
                {enemy.attack(player);}
                System.out.println();
                if(enemy.isAlive() || !player.isAlive())
                {
                    if(player.isAlive())
                    {
                        System.out.println(player.getName() + " has " + player.getCurHealth() + " health left.");
                        System.out.println(enemy.getName() + " has " + enemy.getCurHealth() + " health left.");
                        System.out.println();
                    }
                    else
                    {
                        System.out.println(player.getName() + " has died.");
                        dead = true;
                        inBattle = false;
                    }
                }
                else
                {
                    System.out.println(enemy.getName() + " has been slain.");
                    player.increaseXP(enemy.getXp());
                    player.updateLevel();
                    System.out.println(player.getName() + " Level: " + player.getLevel());
                    System.out.println(enemy.getName() + " dropped: " + enemy.getLoot().getName() + ". Would you like to pick it up? \n 1 Yes \n 2 No");
                    while(true)
                    {
                        String choice = scanner.next();
                        if(choice.equals("Yes") || choice.equals("1"))
                        {
                            player.pickUp(enemy.getLoot());
                            break;
                        }
                        else if(choice.equals("No") || choice.equals("2")) break;
                        else
                        {
                            System.out.println("Invalid Input. Respond with Yes/No or 1/2.");
                        }
                    }
                    inBattle = false;
                }
            }
            else if(playerChoice.equals("Select Item/Weapon"))
            {
                player.printInventory();
                System.out.print("Enter index of desired item: ");
                int index = scanner.nextInt();
                player.selectItem(index);
            }
            else if(playerChoice.equals("Boss"))
            {
                enemies.get(enemies.size()-1).bossInteraction(player, this);
                break;
            }
            else System.out.println("Invalid Input. Choose Number.");
        }


    }
    public void startGame()
    {
        createEnemies();
        System.out.print("Enter Player Name: ");
        this.name = scanner.nextLine();
        System.out.println("\n");
        player = new Player(name, 10, 2, null);
        while (!won)
        {
            interaction();
            if(dead) break;
        }

    }

}
