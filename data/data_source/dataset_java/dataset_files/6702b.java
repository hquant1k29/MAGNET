public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int firstNum, secNum;
		
    Scanner scan = new Scanner(System.in);
		
    System.out.println("Enter first integer:");
		
    firstNum = scan.nextInt();
		
    System.out.println("Enter second integer:");
		
    secNum = scan.nextInt();
		
    int num = (int) (Math.random() * secNum);
		
    System.out.println("Random number: " + ((num > firstNum) ? num : firstNum + num));
		

	}


}