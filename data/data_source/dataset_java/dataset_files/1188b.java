public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int rows = 15;
		
    int [] [] whiteboard = new int [rows + 1] [];
		
    whiteboard [1] = new int [1 + 2];
		
    whiteboard [1] [1] = 1;
		
    for (int r = 2;
		
    r <= rows;
		 r++)  {
		
        whiteboard [r] = new int [r + 2];
			
        for (int c = 1;
			
        c < whiteboard [r].length - 1;
			 c++) whiteboard [r] [c] = whiteboard [r - 1] [c - 1] + whiteboard [r - 1] [c];
			
    
		}
    for (int r = 1;
		
    r <= rows;
		 r++)  {
		
        for (int c = 1;
			
        c < whiteboard [r].length - 1;
			 c++)  {
			
            System.out.printf("%4d  ", whiteboard [r] [c]);
				
        
			}
        System.out.println ();
			
    
		}

	}


}