import java.util.Scanner;
	public class ScoresArrays{
	public static void main(String [] args){
	Scanner input = new Scanner (System.in);
	
	int [] scores = new int [5];
	

	for (int count = 0; count < 5; count ++) {
		System.out.print ("Enter score: ");
		scores[count] = input.nextInt();
	} 
	

	System.out.println("Done collecting!");
	
		for (int count = 0; count < 5; count ++) {
		System.out.println(scores[count]);
	}






}
}