public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner s = new java.util.Scanner(System.in);
		
    System.out.println("Decide range – from:");
		
    int from = s.nextInt();
		
    System.out.println("Decide range – to:");
		
    int to = s.nextInt();
		
    int rndNum = new java.util.Random().ints(from, to+1).findFirst().getAsInt();
		
    System.out.println("Chosen random number is: " + rndNum);
		 

	}


}