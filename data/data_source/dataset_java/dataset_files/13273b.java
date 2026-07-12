public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int stars = 0;
		
    int spaces = 7;
		
    while (stars < 8)  {
		
        for (int i = spaces;
			 i > 0;
			 i--)  {
			
            System.out.print ("*");
				
        
			}
        for (int i = 0;
			 i < stars;
			 i++)  {
			
            System.out.print (" ");
				
        
			}
        stars += 2;
			
        spaces = stars;
			
        System.out.println ();
			
    
		}
    stars = 7;
		
    spaces = 0;
		
    while (stars > 0)  {
		
        for (int i = 0;
			 i < spaces;
			 i++)  {
			
            System.out.print ("*");
				
        
			}
        for (int i = stars;
			 i > 0;
			 i--)  {
			
            System.out.print (" ");
				
        
			}
        stars -= 2;
			
        spaces = 8 - stars;
			
        System.out.println ();
			
    
		}

	}


}