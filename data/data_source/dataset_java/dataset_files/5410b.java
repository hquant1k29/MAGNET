public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int numberOfDays;
		
    int beginningShares;
		
    Scanner reader = new Scanner (System.in);
		
    System.out.print ("Type in length of period: ");
		
    numberOfDays = reader.nextInt ();
		
    System.out.print ("Shares at the beginning: ");
		
    beginningShares = reader.nextInt ();
		
    numberOfDays = verifyInput (numberOfDays, reader);
		
    tableReport (numberOfDays, beginningShares);
		

	}


}