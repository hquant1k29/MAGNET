public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner sc = new Scanner(System.in);
		
    System.out.println("Enter first integer:");
		
    int nOne = sc.nextInt();
		
    System.out.println("Enter second integer:");
		
    int nTwo = sc.nextInt();
		
    int randomInt = new Random().nextInt(nTwo)+1;
		
    System.out.println("Random number: " + Math.max(nOne, randomInt));
		

	}


}