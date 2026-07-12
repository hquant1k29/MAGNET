public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner in = new Scanner(System.in);
		
    System.out.print("Enter a number: ");
		
    int first = in.nextInt();
		
    System.out.println("You entered " + first);
		
    System.out.print("Enter another number: ");
		
    int second = in.nextInt();
		
    System.out.println("You entered " + second);
		
    System.out.println("Random number: " + (int) (Math.random() * second + first));
		

	}


}