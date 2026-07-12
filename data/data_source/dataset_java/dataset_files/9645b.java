public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int row = 1;
		
    while (row <= 7)  {
		
        int space = 7;
			
        while (space >= row)  {
			
            System.out.print ("*");
				
            space = space - 2;
				
        
			}
        int i = 1;
			
        while (i <= row) {
			
            System.out.print (" ");
				
            i = i + 1;
				
        
			}
        System.out.print ("\n");
			
        row = row + 2;
			
    
		}
    int row2 = 5;
		
    while (row2 >= 1)  {
		
        int space2 = 7;
			
        while (space2 >= row2)  {
			
            System.out.print ("*");
				
            space2 = space2 - 2;
				
        
			}
        int i2 = 1;
			
        while (i2 <= row2) {
			
            System.out.print (" ");
				
            i2 = i2 + 1;
				
        
			}
        System.out.print ("\n");
			
        row2 = row2 - 2;
			
    
		}

	}


}