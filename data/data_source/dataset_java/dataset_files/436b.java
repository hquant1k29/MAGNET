public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int numOfDays;
		
    int shares;
		
    Scanner scanobj = new Scanner (System.in);
		
    System.out.print ("Enter number of days for data range: ");
		
    numOfDays = scanobj.nextInt ();
		
    System.out.print ("Stock points from start: ");
		
    shares = scanobj.nextInt ();
		
    numOfDays = validatorFunc (numOfDays, scanobj);
		
    table (numOfDays, shares);
		

	}


}