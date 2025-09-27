import java.util.Scanner;
	public class CalcOperator{
	public static void main(String [] args){
		Scanner input = new Scanner (System.in);
	 	System.out.print("Enter a number: ");
		double number1 = input.nextDouble();
		
		System.out.println("Choose an operation (+,-,*,/)");
		char operator = input.next().charAt(0);
	
		System.out.print("Enter a second number: ");
		double number2 = input.nextDouble();
		
		double result;
		

		if (operator == '+'){
		result = number1 + number2;
		System.out.print(result);
		} else if (operator == '-') {
		result = number1 - number2;
		System.out.print(result);
		} else if (operator == '*') {
		result = number1 * number2;
		System.out.print(result);
		} else if (operator == '/') {
		result = number1 / number2;
		System.out.print(result);
		}	
}
}


