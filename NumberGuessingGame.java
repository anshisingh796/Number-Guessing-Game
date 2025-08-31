import java.util.Scanner;
import java.util.Random;

class NumberGuessingGame 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		boolean playAgain = true;
		
		System.out.println(" Welcome to Number Guessing Game! ");
		while (playAgain)
		{
			int numberToGuess = rand.nextInt(100)+1;
			int userGuess = 0;
			int attempts = 0;
			int maxAttempts =7;
			boolean guessed = false;
			
			System.out.println("\nI have selected a number between 1 and 100.");
			System.out.println("you hava" + maxAttempts + "attempts. Good Luck!");
			
			while(attempts < maxAttempts ){
				System.out.print("Enter your guess: ");
				userGuess = sc.nextInt();
				attempts++;
				
				if(userGuess < numberToGuess){
					System.out.println("Too low! Attempts left: "+ (maxAttempts-attempts));
				}
				
				else if (userGuess > numberToGuess)
				{
					System.out.println("Too high! Attempts left:"+(maxAttempts-attempts));
				}
				
				else{
					System.out.println("Congratuations! You guessed the number in" + attempts + "attempts.");
					int score = (maxAttempts - attempts + 1)*10;
					System.out.println("your score" + score);
					guessed = true;
					break;
					}
			}
			
			if(!guessed){
				System.out.println(" Sorry, you ran out of attempts! The correct number was: "+ numberToGuess);
			}
			
			System.out.println("\nDo you want to play again?(yes/no):");
			String choice = sc.next().toLowerCase();
			if(!choice.equals("yes")){
				playAgain = false;
				System.out.println(" Thanks for Playing! Goodbye: ");
			}
		}
				
			
		sc.close();	
			
	}
}
