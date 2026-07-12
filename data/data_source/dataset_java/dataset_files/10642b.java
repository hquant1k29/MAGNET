public class GPTCloneBench  {

  static void stars()  {
	
    int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 i++)  {
		
        int width;
			
        if (i < 3)  {
			
            width = MAX_WIDTH - i * 2;
				
        
			} else if (i > 3)  {
			
            width = (i - 3) * 2 + 1;
				
        
			} else  {
			
            width = 1;
				
        
			}
        int numSpaces = MAX_WIDTH - width;
			
        final int numFrontSpaces = numSpaces / 2;
			
        final int numBackSpaces = numSpaces - numFrontSpaces;
			
        System.out.println(repeat(' ', numFrontSpaces) + repeat('*', width) + repeat(' ', numBackSpaces));
			
    
		}

	}


}