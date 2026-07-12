public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner reader = new Scanner(System.in);
		
    System.out.print("Enter 1st number: ");
		
    int a = reader.nextInt();
		
    System.out.println("You entered " + a);
		
    System.out.print("Enter 2nd number: ");
		
    int b = reader.nextInt();
		
    System.out.println("You entered " + b);
		
    System.out.println("Random number: " + ((int) Math.random() * b + a));
		

	}


}