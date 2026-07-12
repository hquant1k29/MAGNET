public class GPTCloneBench  {

int maxBlockV3 (String str)  {
	
    int max = 0;
		
    int count = 1;
		
    char o = ' ';
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        char c = str.charAt (i);
			
        if (c == o)  {
			
            max = Math.max(count++, max);
				
        
			} else  {
			
            count = 1;
				
            max = Math.max(count, max);
				
        
			}
        o = c;
			
    
		}
    return max;
		

	}


}