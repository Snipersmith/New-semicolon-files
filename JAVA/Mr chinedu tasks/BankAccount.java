import java.util.Scanner;
 public class BankAccount{
 public static void main(String[]args){
	Scanner input = new Scanner (System.in);

	System.out.print("input balance :");
	int num = input.nextInt();
	if(num <=100){
	System.out.println("Low");
	}else if(num >=100-1000){
	System.out.println("Medium");
	}else if(num>=1000){
	System.out.println("High");
	}

		}
			}




/*pseudo
- Prompt the user to enter an input 
- If the number inputted is greater than or equal 100 to 0 print "Low"
- Hence if the number is from 100-1000 print "Medium"
- If the number is greater or equal to 1000 print "High"
*/