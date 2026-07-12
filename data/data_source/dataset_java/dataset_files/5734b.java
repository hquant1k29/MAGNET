public class GPTCloneBench  {

int maxBlockV4 (String str)  {
	
    int max = 0;
		
    int count = 1;
		
    char o = ' ';
		
    for (int i = 0;
		 i < str.length ();
		 i++)  {
		
        char c = str.charAt (i);
			
        if (c == o)  {
			
            max = count > max ? count ++ : max;
				
        
			} else  {
			
            count = 1;
				
            max = count > max ? count : max;
				
        
			}
        o = c;
			
    
		}
    return max;
		

	}


}