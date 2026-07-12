public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner input =new java.util.Scanner(System.in);
		
    System.out.println("Enter initial range:");
		
    int start = input.nextInt();
		
    System.out.println("Enter end range:");
		
    int end = input.nextInt();
		
    int rndNum = start +(int) (Math.random() * (end - start));
		
    System.out.println("Selected random number is " + rndNum);
		

	}


}