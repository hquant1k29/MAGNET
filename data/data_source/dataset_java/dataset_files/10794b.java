public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    System.out.print("Input first integer: ");
		
    int num1 = scan.nextInt();
		
    System.out.println("You entered " + num1);
		
    System.out.print("Input second integer: ");
		
    int num2 = scan.nextInt();
		
    System.out.println("You entered " + num2);
		
    System.out.println("Random number: " + ((int) (Math.random() * num2) + num1));
		

	}


}