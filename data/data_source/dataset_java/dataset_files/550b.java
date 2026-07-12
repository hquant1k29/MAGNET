public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int number_of_days;
		
    int share_points;
		
    Scanner scan = new Scanner (System.in);
		
    System.out.print ("Enter in length of period: ");
		
    number_of_days = scan.nextInt ();
		
    System.out.print ("Total share points from beginning: ");
		
    share_points = scan.nextInt ();
		
    number_of_days = checkInput (number_of_days, scan);
		
    produceTable (number_of_days, share_points);
		

	}


}