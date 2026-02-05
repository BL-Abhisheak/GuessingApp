import java.util.Scanner;

public class UseCase1GuessingApp {
   int min = 1;
   int max = 100;
   int maxAttempts =7;
   int maxHints =3;

   public static void guess(){
       System.out.println("Guess a number between 1 and 100");
       System.out.println("You have 7 attempts");
       System.out.println("Hints will be given after a wrong guess");
   }


    public static void main() {
        System.out.println("Welcome to the Guessing App");
        guess();

    }
}
