public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int min, max;
		
    java.util.Scanner scanner = new java.util.Scanner(System.in);
		
    System.out.println("Enter lower bound:");
		
    min = scanner.nextInt();
		
    System.out.println("Enter upper bound:");
		
    max = scanner.nextInt();
		
    int random = new java.util.Random().nextInt(max - min + 1) + min;
		
    System.out.println("Generated random number: " + random);
		

	}


}