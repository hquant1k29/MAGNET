public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int numberofDays;
		
    int sharePoints;
		
    Scanner keyboard = new Scanner (System.in);
		
    System.out.print ("Number of days in the period: ");
		
    numberofDays = keyboard.nextInt ();
		
    System.out.print ("Share points on the first day: ");
		
    sharePoints = keyboard.nextInt ();
		
    if (numberofDays < 1 || numberofDays > 30)  {
		
        System.out.print("Enter the valid value (1-30):");
			
        numberofDays = keyboard.nextInt();
			
    
		}
    outPutTablePrinter (numberofDays, sharePoints);
		

	}


}