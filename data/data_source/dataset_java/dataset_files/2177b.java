public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int arr [];
		
    Scanner scan = new Scanner (System.in);
		
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        System.out.print ("Enter a number here: " + (i + 1) + ": ");
			
        arr [i] = scan.nextInt ();
			
    
		}
    for (int i = 0;
		
    i < 5;
		 i ++) System.out.println ("Number is " + (i + 1) + ": " + arr [i]);
		

	}


}