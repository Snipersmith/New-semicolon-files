import java.util.Scanner;
 public class CornFlakesMutiplication{
 public static void main(String [] args){
	Scanner input = new Scanner (System.in);

	System.out.print("Enter any number from 1-12: ");
	int num = input.nextInt();
	
	for (int c = 1; c <= 12; c++) {

	if (c ==1){
	System.out.println(num + " x1 = " + (num *1));
	} else if(c == 2) {
	System.out.println(num + " x2 = " + (num *2));
	}
	else if(c == 3) {
	System.out.println(num + " x3 = " + (num *3));
	}
	else if(c == 4) {
	System.out.println(num + " x4 = " + (num *4));
	}
	else if(c == 5) {
	System.out.println(num + " x5 = " + (num *5));
	}
	else if(c == 6) {
	System.out.println(num + " x6 = " + (num *6));
	}
	else if(c == 7) {
	System.out.println(num + " x7 = " + (num *7));
	}
	else if(c == 8) {
	System.out.println(num + " x8 = " + (num *8));
	}
	else if(c == 9) {
	System.out.println(num + " x9 = " + (num *9));
	}
	else if(c == 10) {
	System.out.println(num + " x10 = " + (num *10));
	}
	else if(c == 11) {
	System.out.println(num + " x11 = " + (num *11));
	}
	else if(c == 12) {
	System.out.println(num + " x12 = " + (num *12));
	}
}
}
}

/*psuedo code
-prompt the user to "enter a number from 1-12" 
-save the number as num  
-save variable as c, create a loop for c (start frm 1 and go up to 12)
-for  each code: Multiply NUM by the current for each stepnumber, print the reasult num x step= answer
-When the programm reaches 12, stop
-end.
*/