public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner input = new java.util.Scanner(System.in);
		
    System.out.println("Enter first number:");
		
    int number1 = input.nextInt();
		
    System.out.println("Enter second number:");
		
    int number2 = input.nextInt();
		
    int num = (int)(Math.random() * (number2 - number1)) + number1;
		
    System.out.println("Random Number: " + num);
		

	}


}