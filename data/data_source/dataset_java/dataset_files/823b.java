public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int arr [];
		
    Scanner scan = new Scanner (System.in);
		
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        System.out.print ("Input a value " + (i + 1) + ": ");
			
        arr [i] = scan.nextInt ();
			
    
		}
    for (int i = 0;
		
    i < 5;
		 i ++) System.out.println ("This is number " + (i + 1) + ": " + arr [i]);
		

	}


}