public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner sc = new java.util.Scanner(System.in);
		
    System.out.println("Set minimum limit:");
		
    int lowerLimit = sc.nextInt();
		
    System.out.println("Set maximum limit:");
		
    int upperLimit = sc.nextInt();
		
    int randomNum = (int)(Math.random() * (upperLimit - lowerLimit)) + lowerLimit;
		
    System.out.println("Generated random number: " + randomNum);
		

	}


}