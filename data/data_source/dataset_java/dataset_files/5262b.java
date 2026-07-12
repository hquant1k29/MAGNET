public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int numberofDays;
		
    int sharePoints;
		
    Scanner scanner = new Scanner (System.in);
		
    System.out.print ("Enter the number of days in the period: ");
		
    numberofDays = scanner.nextInt ();
		
    System.out.print ("Enter the share points on the first day: ");
		
    sharePoints = scanner.nextInt ();
		
    numberofDays = numDaysValidator (numberofDays, scanner);
		
    percentChangeCalculatorAndTablePrinter (numberofDays, sharePoints);
		

	}


}