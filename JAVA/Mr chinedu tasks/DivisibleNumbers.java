import java.util.Scanner;
 public class DivisibleNumbers{
 public static void main(String[]args){
	Scanner input = new Scanner (System.in);

	System.out.print("Enter any number:");
	int num = input.nextInt();
	if(num % 3 ==0){
	System.out.println("Divisible by 3");
	}else if(num % 5 ==0){
	System.out.println("Divisible by 5");
	}else if(num % 3 ==0 && num % 5 ==0){
	System.out.println("Divisible by both");
	}else{
	System.out.println("Not divisible");
			}
		}
}


/*pseudo
- Prompt the user to enter an input 
- If the number is divisible by 3 with 0 remainder, print "Divisible by 3"
- If the number is divisible by 5 with 0 remainder, print "Divisible by 5"
- If the number is dividible by both 3 & 5 with 0 remainder prit "Divisible by both"
- if not print not divisible 
*/