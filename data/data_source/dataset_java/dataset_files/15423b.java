public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner s = new java.util.Scanner(System.in);
		
    System.out.println("Input range start:");
		
    int startRng = s.nextInt();
		
    System.out.println("Input range end:");
		
    int endRng = s.nextInt();
		
    int randomNum = new java.util.Random().nextInt(endRng - startRng) + startRng;
		
    System.out.println("Number you got is " + randomNum);
		 

	}


}