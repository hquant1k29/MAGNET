public class GPTCloneBench  {

public static void main(String[] args)  {
	
    java.util.Scanner sc = new java.util.Scanner(System.in);
		
    System.out.println("Input minimum value:");
		
    int minVal = sc.nextInt();
		
    System.out.println("Input maximum value:");
		
    int maxVal = sc.nextInt();
		
    int randomNumber = minVal + (int)(Math.random() * ((maxVal - minVal) + 1));
		
    System.out.println("Generated Random Number is " + randomNumber);
		

	}


}