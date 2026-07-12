public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int a, b;
		
    Scanner inputReader = new Scanner(System.in);
		
    System.out.print("First number: ");
		
    a = inputReader.nextInt();
		
    System.out.print("Second number: ");
		
    b = inputReader.nextInt();
		
    System.out.println("You entered " + a + " and " + b);
		
    System.out.println("Random number: " + Math.max(a, Math.random() * b));
		

	}


}