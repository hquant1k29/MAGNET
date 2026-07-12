public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int rows = 15;
		
    int [] [] board = new int [rows + 1] [];
		
    board [1] = new int [1 + 2];
		
    board [1] [1] = 1;
		
    for (int row = 2;
		
    row <= rows;
		 row++)  {
		
        board [row] = new int [row + 2];
			
        for (int col = 1;
			
        col < board [row].length - 1;
			 col++) board [row] [col] = board [row - 1] [col - 1] + board [row - 1] [col];
			
    
		}
    for (int row = 1;
		
    row <= rows;
		 row++)  {
		
        for (int col = 1;
			
        col < board [row].length - 1;
			 col++)  {
			
            System.out.print (String.format("%5s", board [row] [col]));
				
        
			}
        System.out.println ();
			
    
		}

	}


}