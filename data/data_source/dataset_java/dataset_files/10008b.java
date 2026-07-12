public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int stars = 0;
		
    int spaces = 7;
		
    while (stars < 8)  {
		
        int currentSpaces = spaces;
			
        while (currentSpaces > 0)  {
			
            System.out.print ("*");
				
            currentSpaces --;
				
        
			}
        int lineLineStars = stars;
			
        while (lineLineStars > 0)  {
			
            System.out.print (" ");
				
            lineLineStars --;
				
        
			}
        stars += 2;
			
        spaces = stars;
			
        System.out.print ("\n");
			
    
		}
    stars = 7;
		
    spaces = 0;
		
    while (stars > 0)  {
		
        int currentSpaces = spaces;
			
        while (currentSpaces < 7)  {
			
            System.out.print ("*");
				
            currentSpaces ++;
				
        
			}
        int lineLineStars = stars;
			
        while (lineLineStars > 0)  {
			
            System.out.print (" ");
				
            lineLineStars --;
				
        
			}
        stars -= 2;
			
        spaces = 8 - stars;
			
        System.out.print ("\n");
			
    
		}

	}


}