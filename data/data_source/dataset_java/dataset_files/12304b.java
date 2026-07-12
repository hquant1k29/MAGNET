public class GPTCloneBench  {

  static void stars()  {
	
    for (int i = 0;
		 i < 7;
		 i++)  {
		
        int width;
			
        if (i < 3)  {
			
            width = (7-2*i);
				
        
			} else if (i > 3)  {
			
            width = 2*(i-3) + 1;
				
        
			} else  {
			
            width = 1;
				
        
			}
        int k = 0;
			
        while (k < (7 - width) / 2)  {
			
            System.out.print(" ");
				
            k++;
				
        
			}
        int j = 0;
			
        while (j < width)  {
			
            System.out.print("*");
				
            j++;
				
        
			}
        int m = 0;
			
        while (m < (7 - width) / 2)  {
			
            System.out.print(" ");
				
            m++;
				
        
			}
        System.out.println();
			
    
		}

	}


}