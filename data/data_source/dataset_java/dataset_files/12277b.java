public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner in = new java.util.Scanner(System.in);
		
    System.out.println("Lower limit:");
		
    int lower = in.nextInt();
		
    System.out.println("Upper limit:");
		
    int upper = in.nextInt();
		
    int randomNum = new java.util.Random().nextInt((upper - lower) + 1) + lower;
		
    System.out.println("Random number: " + randomNum);
		

	}


}