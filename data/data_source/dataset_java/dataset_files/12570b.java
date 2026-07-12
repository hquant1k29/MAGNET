public class GPTCloneBench  {

  static void stars()  {
	
    final int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 ++i)  {
		
        int width;
			
        if (i < 3)  {
			
            width = MAX_WIDTH - i * 2;
				
        
			} else if (i > 3)  {
			
            width = (i - 3) * 2 + 1;
				
        
			} else  {
			
            width = 1;
				
        
			}        String spaces = new String(new char[( MAX_WIDTH - width ) / 2]).replace('\0', ' ');
			        StringBuilder stars = new StringBuilder(width);
			
        for (int s = 0;
			 s < width;
			 s++)  {
			
            stars.append('*');
				
        
			}        System.out.println(spaces + stars + spaces);
			
    
		}

	}


}