import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean go = true;
        while(go)
        {
            System.out.println("Game Starting...");
            Game game = new Game();
            game.startGame();
            if(game.won)
            {
                System.out.println("YOU WON");
                go = false;
            }
            else
            {
                System.out.println("Would you like to give up? Yes/No");
                Scanner scanner = new Scanner(System.in);
                String firstScan = scanner.next();
                if(firstScan.equals("Yes") || firstScan.equals("yes")) go = false;
                else if(firstScan.equals("No") || firstScan.equals("no")) go = true;
                else {
                    while(true)
                    {
                        System.out.println("Would you like to give up? Yes/No");
                        String secondScan = scanner.next();
                        if(secondScan.equals("Yes") || secondScan.equals("yes"))
                        {
                            go = false;
                            break;
                        }
                        else if(secondScan.equals("No") || secondScan.equals("no")) break;
                    }
                }
            }

        }
    }
}
