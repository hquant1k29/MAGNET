public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int num_days;
		
    int num_shares;
		
    Scanner s = new Scanner (System.in);
		
    System.out.print ("Length of time period: ");
		
    num_days = s.nextInt ();
		
    System.out.print ("Number of shares at beginning: ");
		
    num_shares = s.nextInt ();
		
    num_days = validateInput (num_days, s);
		
    printTable (num_days, num_shares);
		

	}


}