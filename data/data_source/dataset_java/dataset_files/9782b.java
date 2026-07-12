public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int row;
		 
    int space;
		 
    int i;
		 
    row = 1;
		 
    while (row <= 7)  {
		
        space = 7;
			 
        while (space >= row)  {
			
            System.out.print ("*");
				
            space -= 2;
				 
        
			}
        i = 1;
			 
        i = row;
			 
        while (i >= 1)  {
			
            System.out.print (" ");
				
            i--;
				  
        
			}
        System.out.print ("\n");
			
        row += 2;
			 
    
		}
    row = 5;
		 
    while (row >= 1)  {
		
        space = 7;
			 
        while (space >= row)  {
			
            System.out.print ("*");
				
            space -= 2;
				 
        
			}
        i = 1;
			 
        i = row;
			 
        while (i >= 1)  {
			
            System.out.print (" ");
				
            i--;
				  
        
			}
        System.out.print ("\n");
			
        row -= 2;
			 
    
		}

	}


}