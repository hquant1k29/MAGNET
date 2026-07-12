public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int a, b;
		
    Scanner scanner = new Scanner(System.in);
		
    System.out.print("First integer: ");
		
    a = scanner.nextInt();
		
    System.out.println("You entered " + a);
		
    System.out.print("Second integer: ");
		
    b = scanner.nextInt();
		
    System.out.println("You entered " + b);
		
    System.out.println("Random number: " + Math.max(a + (Math.random() * b), a));
		

	}


}