public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int arr [] = new int[5];
		
    Scanner scan = new Scanner (System.in);
		
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        System.out.print ("Please enter a number for arr[" + i + "]: ");
			
        arr [i] = scan.nextInt ();
			
    
		}
    for (int i = 0;
		 i < 5;
		 i ++) System.out.println ("arr[" + i + "]: " + arr [i]);
		

	}


}