public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner userInput = new Scanner(System.in);
		
    System.out.println("Enter first number:");
		
    int firstNum = userInput.nextInt();
		
    System.out.println("First number is " + firstNum );
		
    System.out.println("Enter second number:");
		
    int secondNum = userInput.nextInt();
		
    System.out.println("Second number is " + secondNum);
		
    int max = (int) (Math.random() * secondNum);
		
    System.out.println("Random number: " + Math.max(max, firstNum));
		

	}


}