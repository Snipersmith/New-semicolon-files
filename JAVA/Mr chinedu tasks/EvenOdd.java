import java.util.Scanner;
 public class EvenOdd{
 public static void main(String[]args){
	Scanner input = new Scanner (System.in);

	 System.out.print("Enter any number: ");
	int num = input.nextInt();
	if(num % 2 ==0){
	 System.out.println("Even number");
      }
      else if(num % 2 == 1){
	 System.out.println("Odd number");
	}
	else{
	 System.out.println("invalid");
	}
}
}


 /*pseudo 
*Prompt the user to enter any number 
*Check if the number is divisible by 2 and remains 0
*Print even if yes
*Check if the number is divisible by 2 and remains 1
*Print odd
*Else print out invalid if not a number 
*/