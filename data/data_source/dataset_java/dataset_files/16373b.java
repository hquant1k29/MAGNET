public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner sc = new java.util.Scanner(System.in);
		
    System.out.println("Enter your range – from:");
		
    int from = sc.nextInt();
		
    System.out.println("Enter your range – to:");
		
    int to = sc.nextInt();
		
    int rnd = new java.util.Random().ints(from, to+1).findFirst().getAsInt();
		
    System.out.println("Random number is: " + rnd);
		 

	}


}