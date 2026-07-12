public class GPTCloneBench  {

public static void main (String [] args)  {
	
    for (int row = 1;
		
    row <= 7;
		 row += 2)  {
		
        for (int space = 6;
			 space >= row-1;
			 space -= 2)  {
			
            System.out.print ("*");
				
        
			}
        for (int i = 0;
			
        i < row;
			 i ++)  {
			
            System.out.print (" ");
				
        
			}
        System.out.print ("\n");
			
    
		}
    for (int row = 5;
		
    row >= 1;
		 row -= 2)  {
		
        for (int space = 6;
			
        space >= row-1;
			 space -= 2)  {
			
            System.out.print ("*");
				
        
			}
        for (int i = 0;
			
        i < row;
			 i ++)  {
			
            System.out.print (" ");
				
        
			}
        System.out.print ("\n");
			
    
		}

	}


}