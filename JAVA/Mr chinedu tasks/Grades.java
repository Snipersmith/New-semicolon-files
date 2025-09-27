import java.util.Scanner;
	public class Grades{
	public static void main(String[]args){
		Scanner input = new Scanner (System.in);

		System.out.print("Enter grade (A-F):");
		char grade= input.next().toUpperCase().charAt(0);

		if(grade=='A'){
		System.out.println("Passed");
		}else if(grade=='B'){
		System.out.println("Passed");
		}else if(grade=='C'){
		System.out.println("Passed");
		}else if(grade=='D'){
		System.out.println("Passed");
		}else if(grade=='F'){
		System.out.println("Failed");
		}
		else{
		System.out.println("invalid");
		}
	}
}


/* pseudo
- Prompt the user to enter a grade between A to F 
- if the user inputs grade is A, print "Passsed"
- if the user inputs grade is B, print "Passsed"
- if the user inputs grade is C, print "Passsed"
- if the user inputs grade is D, print "Passsed"
- if the user inputs grade is F, print "Failed"
- if the user inputs grade is not ABCD or F print invalid.
*/	