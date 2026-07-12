public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner input =new java.util.Scanner(System.in);
		
    System.out.println("Give the first limit:");
		
    int first = input.nextInt();
		
    System.out.println("Give the second limit:");
		
    int second = input.nextInt();
		
    int rndNum = first +(int) (Math.random() * (second - first));
		
    System.out.println("Random number picked is " + rndNum);
		

	}


}