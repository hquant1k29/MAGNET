public class GPTCloneBench  {

  static void stars()  {
	
    int MAX_WIDTH = 7;
		
    for (int i = 0;
		 i < MAX_WIDTH;
		 ++i)  {
		
        int width;
			
        if (i < 3)  {
			
            width = MAX_WIDTH - 2 * i;
				
        
			} else if (i > 3)  {
			
            width = (i - 3) * 2 + 1;
				
        
			} else  {
			
            width = 1;
				
        
			}
        char[] chars = new char[width];
			
        Arrays.fill(chars, '*');
			
        System.out.println(String.format("%" + (MAX_WIDTH - width) / 2 + "s%s%" + (MAX_WIDTH - width) / 2 + "s", "",
                new String(chars), ""));
			
    
		}

	}


}