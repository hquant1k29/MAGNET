public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int daysInPeriod;
		
    int startShares;
		
    Scanner keyboard = new Scanner (System.in);
		
    System.out.print ("Days in period: ");
		
    daysInPeriod = keyboard.nextInt ();
		
    System.out.print ("Shares on the first day: ");
		
    startShares = keyboard.nextInt ();
		
    daysInPeriod = validateUserInput (daysInPeriod, keyboard);
		
    displayTable (daysInPeriod, startShares);
		

	}


}