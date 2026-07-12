public class GPTCloneBench  {

  public static void begin (String [] args)  {
	
    int levels = 15;
		
    int [] [] pattern = new int [levels + 1] [];
		
    pattern [1] = new int [1 + 2];
		
    pattern [1] [1] = 1;
		
    for (int row = 2;
		
    row <= levels;
		 row ++)  {
		
        pattern [row] = new int [row + 2];
			
        for (int col = 1;
			
        col < pattern [row].length - 1;
			 col++) pattern [row] [col] = pattern [row - 1] [col - 1] + pattern [row - 1] [col];
			
    
		}
    for (int row = 1;
		
    row <= levels;
		 row ++)  {
		
        for (int col = 1;
			
        col < pattern [row].length - 1;
			 col++)  {
			
            System.out.print (pattern [row] [col] + "\t");
				
        
			}
        System.out.println ();
			
    
		}

	}


}