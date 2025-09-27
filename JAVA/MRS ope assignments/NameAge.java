import java.util.Scanner;
 public class NameAge {
  public static void main(String[]args){
	Scanner input = new Scanner (System.in);



	System.out.print("Enter first name: ");
	String first = input.nextLine();

	System.out.print("Enter first age: ");
	int age1 = input.nextInt();

	System.out.print("Enter second name: ");
	String second = input.next();
	
	System.out.print("Enter second age: ");
	int age2 = input.nextInt();

	System.out.print("Enter Third name: ");
	String third = input.next();
	
	System.out.print("Enter Third age: ");
	int age3 = input.nextInt();
	
	
	if (age1 >= age2 && age1 >= age3){
	System.out.println("Oldest Person is: " + first);
	}
	else if (age2 >= age1 && age2 >= age3){
	System.out.println("Oldest Person is: " + second);
	}
	else if (age3 >= age2 && age3 >= age3){
	System.out.println("Oldest Person is: " + third);
	}

	if (age1 <= age2 && age1 <= age3){
	System.out.println("Youngest Person is: " + first);
	}
	else if (age2 <= age1 && age2 <= age3){
	System.out.println("Youngest Person is: " + second);
	}
	else if (age3 <= age2 && age3 <= age3){
	System.out.println("Youngest Person is: " + third);
	}

	}
}	
	

















