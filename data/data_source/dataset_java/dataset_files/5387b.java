public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int rows = 15;
		
    int [] [] pascals = new int [rows + 1] [];
		
    pascals [1] = new int [1 + 2];
		
    pascals [1] [1] = 1;
		
    for (int r = 2;
		
    r <= rows;
		 r ++)  {
		
        pascals [r] = new int [r + 2];
			
        for (int col = 1;
			
        col < pascals [r].length - 1;
			 col++) pascals [r] [col] = pascals [r - 1] [col - 1] + pascals [r - 1] [col];
			
    
		}
    for (int r = 1;
		
    r <= rows;
		 r ++)  {
		
        for (int c = 1;
			
        c < pascals [r].length - 1;
			 c ++)  {
			
            System.out.print (pascals [r] [c] + " ");
				
        
			}
        System.out.println ();
			
    
		}

	}


}