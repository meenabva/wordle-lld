import Service.GameManager;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome to wordle game!");
        GameManager gameManager = new GameManager();
        System.out.println("Startng wordle game: Guess the 5 letter word of the day.");
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < gameManager.getNoOfTurn(); i ++){
            System.out.println("Enter your guess: ");
            String word = scanner.nextLine();
            if (gameManager.getUserInputWord(word)){
                break;
            }
        }
    }
}