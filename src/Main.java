import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        String playAgain = "y";

        System.out.println("Craps game");

        while (playAgain.equalsIgnoreCase("y")) {

            // Roll 1
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int crapsRoll = die1 + die2;

            System.out.println("\nFirst Roll:");
            System.out.println("Die 1: " + die1);
            System.out.println("Die 2: " + die2);
            System.out.println("Sum: " + crapsRoll);

            // craps out, natural, or point
            if (crapsRoll == 2 || crapsRoll == 3 || crapsRoll == 12) {
                System.out.println("You crapped out");


            } else if (crapsRoll == 7 || crapsRoll == 11) {
                System.out.println("You won with a natural");


            } else {
                int point = crapsRoll;
                System.out.println("The point is now " + point + ".");

                boolean rolling = true;

                while (rolling) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    crapsRoll = die1 + die2;

                    System.out.println("\nTrying for point...");
                    System.out.println("Die 1: " + die1);
                    System.out.println("Die 2: " + die2);
                    System.out.println("Sum: " + crapsRoll);

                    if (crapsRoll == point) {
                        System.out.println("Made a point and won.");
                        rolling = false;
                    } else if (crapsRoll == 7) {
                        System.out.println("Got a seven and lost");
                        rolling = false;
                    } else {
                        System.out.println("Still trying for point " + point + ".");
                    }
                }
            }

            System.out.print("\nDo you want to continue to play? (y/n): ");
            playAgain = in.nextLine();
        }

        in.close();
    }
}