import java.util.Scanner;

public class FavouriteNumber{

public static void main (String[] args){

 	Scanner input = new Scanner(System.in);

	System.out.println("Guess a number: ");
	int guess = input.nextInt();

	int FavouriteNomber = 7;
	if(guess == FavouriteNomber){

	System.out.print("That's my favorite number");

	}

	else {

	System.out.print("Nice try guess again");
	}

}
}

