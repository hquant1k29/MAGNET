public class GPTCloneBench  {

 public static void main (String [] args) {
	
    int duration;
		
    int ending_points;
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Enter total days of data: ");
		
    duration = input.nextInt ();
		
    System.out.print ("Number of stock points at start: ");
		
    ending_points = input.nextInt ();
		
    duration = validatorFunction (duration, input);
		
    generateTable (duration, ending_points);
		

	}


}