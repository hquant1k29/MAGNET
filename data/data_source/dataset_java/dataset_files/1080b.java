public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int arr [];
		
    Scanner scan = new Scanner (System.in);
		
    for (int j = 0;
		
    j < 5;
		 j ++)  {
		
        System.out.print ("Enter number " + (j + 1) + ": ");
			
        arr [j] = scan.nextInt ();
			
    
		}
    for (int j = 0;
		
    j < 5;
		 j ++) System.out.println ("Number " + (j + 1) + ": " + arr [j]);
		

	}


}