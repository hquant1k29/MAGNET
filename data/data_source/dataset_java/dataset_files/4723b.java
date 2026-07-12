public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    int numDays;
		
    int points;
		
    Scanner reader = new Scanner (System.in);
		
    System.out.print ("Length of time: ");
		
    numDays = reader.nextInt ();
		
    System.out.print ("Stock points at the start: ");
		
    points = reader.nextInt ();
		
    numDays = validate (numDays, reader);
		
    showTable (numDays, points);
		

	}


}