import java.util.Scanner;

public class VowelsandConsonant {
public static void main(String [] args) {

	Scanner input = new Scanner (System.in);
	System.out.print("Enter a letter: ");
	char ch = input.next().charAt(0);
	

	if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {

	if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'|| ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O'|| ch == 'U') {
	System.out.println(ch + " is a Vowel");
	}
	
	else  {
	System.out.println(ch + " is a Consonant");
	}
									}
	else {
	System.out.println("is an invalid input");
	}

}
}

/*
PSUEDO CODE
- prompt the user to enter a letter
- checks if letter inputed is from a-z in lower case and in Upper case 
- check if letter inputed are vowels in lower case and in Upper case 
- if it is a letter but not a vowel, it is a consonant
- if not not a letter from a-z, it is an invalid input.
*/