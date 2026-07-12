public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    for (int row = 1;
		 row <= 7;
		 row += 2)  {
		
        int currentSpaces = 7;
			
        while (currentSpaces >= row)  {
			
            System.out.print ("*");
				
            currentSpaces--;
				
        
			}
        int currentStars = row;
			
        while (currentStars > 0)  {
			
            System.out.print (" ");
				
            currentStars--;
				
        
			}
        System.out.print ("\n");
			
    
		}
    for (int row = 5;
		 row >= 1;
		 row -= 2)  {
		
        int currentSpaces = 7;
			
        while (currentSpaces >= row)  {
			
            System.out.print ("*");
				
            currentSpaces--;
				
        
			}
        int currentStars = row;
			
        while (currentStars > 0)  {
			
            System.out.print (" ");
				
            currentStars--;
				
        
			}
        System.out.print ("\n");
			
    
		}

	}


}