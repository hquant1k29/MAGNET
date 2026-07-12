public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int arr [] = new int[5];
		
    Scanner scan = new Scanner (System.in);
		
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        System.out.print ("Please enter the value of index " + i + ": ");
			
        arr [i] = scan.nextInt ();
			
    
		}
    for (int i = 0;
		
    i < 5;
		 i ++)  {
		
        int index_num = i + 1;
			
        System.out.println ("Value of index " + index_num + ": " + arr[i]);
			
    
		}

	}


}