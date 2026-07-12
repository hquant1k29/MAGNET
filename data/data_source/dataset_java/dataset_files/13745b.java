public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int stars = 0;
		
    while (stars < 8)  {
		
        for (int i = 0;
			 i < 7 - stars;
			 i++)  {
			
            System.out.print ("*");
				
        
			}
        int currentSpaces = stars;
			
        while (currentSpaces > 0)  {
			
            System.out.print (" ");
				
            currentSpaces--;
				
        
			}
        stars += 2;
			
        System.out.println ();
			
    
		}
    stars = 7;
		
    while (stars > 0)  {
		
        for (int i = 0;
			 i < 8 - stars;
			 i++)  {
			
            System.out.print ("*");
				
        
			}
        int currentSpaces = stars;
			
        while (currentSpaces > 0)  {
			
            System.out.print (" ");
				
            currentSpaces--;
				
        
			}
        stars -= 2;
			
        System.out.println ();
			
    
		}

	}


}