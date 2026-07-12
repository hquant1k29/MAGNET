public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int arr [] = new int[5];
		
    Scanner scan = new Scanner (System.in);
		
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        int num = i + 1;
			
        System.out.print ("Please enter number " + num + ":  ");
			
        arr [i] = scan.nextInt ();
			
    
		}
    
    for (int i = 0;
		 i < 5;
		 i ++)  {
		
        int num = i + 1;
			 
        System.out.println ("Number " + num + ":  " + arr[i]);
			
    
		}

	}


}