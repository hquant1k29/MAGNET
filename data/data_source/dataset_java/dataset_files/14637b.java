public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    System.out.print("Enter two integers: ");
		
    int a = scanner.nextInt();
		
    int b = scanner.nextInt();
		
    System.out.println("You keyed in " + a + ", " + b);
		
    System.out.println("Random number: " + Math.max(Math.random() * a, b));
		

	}


}