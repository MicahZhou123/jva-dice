import java.util.Scanner;
import java.lang.Math;

public class JavaDice3 {

    public static int rollDie() {
        int diceRoll = (int) (Math.random() * 6) + 1; 
        return diceRoll;
    }

    public static void printDie(int value) {
        System.out.println(" _______");
        if (value == 1) {
            System.out.println("|       |");
            System.out.println("|   o   |");
            System.out.println("|_______|");
        } else if (value == 2) {
            System.out.println("| o     |");
            System.out.println("|       |");
            System.out.println("|_____o_|");
        } else if (value == 3) {
            System.out.println("| o     |");
            System.out.println("|   o   |");
            System.out.println("|_____o_|");
        } else if (value == 4) {
            System.out.println("| o   o |");
            System.out.println("|       |");
            System.out.println("|_o___o_|");
        } else if (value == 5) {
            System.out.println("| o   o |");
            System.out.println("|   o   |");
            System.out.println("|_o___o_|");
        } else if (value == 6) {
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("|_o___o_|");
        }
    }

    public static void main(String[] args) {

        int dice1 = rollDie();
        int dice2 = rollDie();

        System.out.println("Die 1:");
        printDie(dice1);

        System.out.println("Die 2:");
        printDie(dice2);

    }
}
