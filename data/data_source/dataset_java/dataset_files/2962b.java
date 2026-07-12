public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int arr [];
		
    Scanner scan = new Scanner (System.in);
		
    for (int k = 0;
		
    k < 5;
		 k ++)  {
		
        System.out.print ("Enter number " + (k + 1) + ": ");
			
        arr [k] = scan.nextInt ();
			
    
		}
    for (int k = 0;
		
    k < 5;
		 k ++) System.out.println ("Number " + (k + 1) + ": " + arr [k]);
		

	}


}