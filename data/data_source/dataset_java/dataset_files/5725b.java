public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int arr [];
		
    Scanner scan = new Scanner (System.in);
		
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        System.out.print ("Please enter the number for index " + i + ": ");
			
        arr [i] = scan.nextInt ();
			
    
		}
    for (int i = 0;
		
    i < 5;
		 i ++) System.out.println ("This number at index " + i + " is: " + arr [i]);
		

	}


}