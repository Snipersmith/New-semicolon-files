import java.util.Scanner;

public class FatherSonAge{
public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	int father = 0;
	int son = 0;
	int years = 0; 

	
	System.out.print("Enter father's age 1-80: ");
	father = input.nextInt();
	
	System.out.print("Enter son's age 1-80: ");
	son = input.nextInt();

	if(father > son && father <= 80 && son >= 1){
		years = 2* son-father;
		System.out.println("Years: " + years);
	} 

		else {
		System.out.println("Invalid input!");
	}

}
}

/*
- Create a three variables 
- Name one father
- Name one  son 
- Name one years  
- Prompt the user to enter two numbers from 1-80
- Save the numbers
- 
*/