public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int rows = 15;
		
    int [] [] tri = new int [rows + 1] [];
		
    tri [1] = new int [1 + 2];
		
    tri [1] [1] = 1;
		
    for (int row = 2;
		
    row <= rows;
		 row++)  {
		
        tri [row] = new int [row + 2];
			
        for (int col = 1;
			
        col < tri [row].length - 1;
			 col++) tri [row] [col] = tri [row - 1] [col - 1] + tri [row - 1] [col];
			
    
		}
    for (int row = 1;
		
    row <= rows;
		 row++)  {
		
        for (int col = 1;
			
        col < tri [row].length - 1;
			 col++)  {
			
            System.out.print (String.format("%-6s", tri [row] [col]));
				
        
			}
        System.out.println ();
			
    
		}

	}


}