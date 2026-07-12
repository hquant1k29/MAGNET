public class GPTCloneBench  {

static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    int width;
		
    for (int i = 0;
		
    i < 7;
		 ++i)  {
		
        if (i < 3) width = MAX_WIDTH - i * 2;
			
        else if (i > 3) width = (i - 3) * 2 + 1;
			
        else width = 1;
			        int j = 0, k = 0, l = 0;
			
        for (;
			
        j < (MAX_WIDTH - width) / 2;
			 ++j)  {
			
            System.out.print (" ");
				
        
			}
        for (;
			
        k < width;
			 ++k)  {
			
            System.out.print ("*");
				
        
			}
        for (;
			
        l < (MAX_WIDTH - width) / 2;
			 ++l)  {
			
            System.out.print (" ");
				
        
			}
        System.out.println ();
			
        
		}

	}


}