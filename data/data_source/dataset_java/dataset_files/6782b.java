public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int num1, num2;
		
    Scanner scanUser = new Scanner(System.in);
		
    System.out.println("Enter first number:");
		
    num1 = scanUser.nextInt();
		
    System.out.println("You entered: " + num1);
		
    System.out.println("Enter second number:");
		
    num2 = scanUser.nextInt();
		
    System.out.println("You entered: " + num2);
		
    System.out.println("Random number: " + Math.max((Math.random() * num2), num1));
		

	}


}