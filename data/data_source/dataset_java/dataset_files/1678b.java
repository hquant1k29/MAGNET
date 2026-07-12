public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int n = 15;
		
    int [] [] PascalTriangle = new int [n + 1] [];
		
    PascalTriangle [1] = new int [1 + 2];
		
    PascalTriangle [1] [1] = 1;
		
    for (int row = 2;
		
    row <= n;
		 row++)  {
		
        PascalTriangle [row] = new int [row + 2];
			
        for (int col = 1;
			
        col < PascalTriangle [row].length - 1;
			 col++) PascalTriangle [row] [col] = PascalTriangle [row - 1] [col - 1] + PascalTriangle [row - 1] [col];
			
    
		}
    for (int row = 1;
		
    row <= n;
		 row++)  {
		
        for (int col = 1;
			
        col < PascalTriangle [row].length - 1;
			 col++)  {
			
            System.out.print (PascalTriangle [row] [col] + "\t");
				
        
			}
        System.out.println ();
			
    
		}

	}


}