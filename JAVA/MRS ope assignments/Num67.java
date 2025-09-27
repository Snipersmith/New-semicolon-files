import java.util.Scanner;
 public class Num67 {
  public static void main(String [] args){
	Scanner input = new Scanner(System.in);
		System.out.print("Enter an interger: ");
		int number = input.nextInt();

	if( number % 6 == 0 || number % 7 == 0 ){
		System.out.println("The number is a multiple of 6 or 7.");
	}else {
		System.out.println("The number is not a multiple of 6 or 7");
	}

}

}