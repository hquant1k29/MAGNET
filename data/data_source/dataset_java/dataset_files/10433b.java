public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    System.out.println("Enter first number:");
		
    int firstNum = scan.nextInt();
		
    System.out.println("You entered: " + firstNum);
		
    System.out.println("Now enter second number:");
		
    int secondNum = scan.nextInt();
		
    System.out.println("You entered: " + secondNum);
		
    System.out.println("Random number: " + Math.max((Math.random() * firstNum), secondNum));
		

	}


}