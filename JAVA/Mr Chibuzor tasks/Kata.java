
public  class Kata{


public static int factorOf(int number){

int counter = 0;
int number1 = 0;

for (int count= 1; count <= number1; count++ ){
	if (number1 % count == 0 ){
	counter++;
}
return counter;
} 




/* public static boolean isOdd(int number){

 
        return number % 2 == 1;
    }*/ 




public static boolean isLeapYear(int year){

if (year % 4 == 0 && year % 100 != 0){
return true;
}
if (year % 4 == 0 && year % 100 == 0 && year % 400 == 0){
return true;
}
else{
return false;
}
}




public static boolean isPrime(int numberToCheck){

int counter = 0;
for(int count =1; count <= numberToCheck; count++ ){

	if(numberToCheck % count ==0){
		counter ++;
	}

}
return true;

}















}
