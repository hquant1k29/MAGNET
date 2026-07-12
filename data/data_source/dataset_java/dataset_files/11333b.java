public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println("Number of days in the period: ");
		
    int numberOfDays = new Scanner(System.in).nextInt();
		
    System.out.println("Share points on the first day: ");
		
    int sharePoints = new Scanner(System.in).nextInt();
		
    numberOfDays = validator(numberOfDays, new Scanner(System.in));
		
    outPutTablePrinter(numberOfDays, sharePoints);
		

	}


}