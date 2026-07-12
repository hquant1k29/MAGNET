public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int num = 15;
		
    int [] [] triangle = new int [num + 1] [];
		
    triangle [1] = new int [1 + 2];
		
    triangle [1] [1] = 1;
		
    for (int row = 2;
		
    row <= num;
		 row++)  {
		
        triangle [row] = new int [row + 2];
			
        for (int col = 1;
			
        col < triangle [row].length - 1;
			 col++) triangle [row] [col] = triangle [row - 1] [col - 1] + triangle [row - 1] [col];
			
    
		}
    for (int row = 1;
		
    row <= num;
		 row++)  {
		
        for (int col = 1;
			
        col < triangle [row].length - 1;
			 col++)  {
			
            System.out.print (triangle [row] [col] + " ");
				
        
			}
        System.out.println ();
			
    
		}

	}


}