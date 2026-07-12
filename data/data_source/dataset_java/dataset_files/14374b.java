public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner reader = new Scanner(System.in);
		
    System.out.print("Enter first number: ");
		
    int numA = reader.nextInt();
		
    System.out.println("You keyed in " + numA);
		
    System.out.print("Enter second number: ");
		
    int numB = reader.nextInt();
		
    System.out.println("You keyed in " + numB);
		
    System.out.println("Random number: " + Math.max(numA, (Math.random() * numB)));
		

	}


}