public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int length_of_period;
		
    int stock_points;
		
    Scanner in = new Scanner (System.in);
		
    System.out.print ("How many days are in this time span? ");
		
    length_of_period = in.nextInt ();
		
    System.out.print ("Beginning stock points value: ");
		
    stock_points = in.nextInt ();
		
    length_of_period = check (length_of_period, in);
		
    presentTable (length_of_period, stock_points);
		

	}


}