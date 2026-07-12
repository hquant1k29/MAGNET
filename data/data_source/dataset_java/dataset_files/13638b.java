public class GPTCloneBench  {

public static void removeDuplicates10 (char [] str)  {
	
    int end = 1;
		
    for (int i = 1;
		 i < str.length;
		 i++)  {
		
        int j;
			
        for (j = 0;
			 j < end;
			 j++)  {
			
            if (str[i] == str[j])
                break;
				
        
			}
        if (j == end)  {
			
            str[end] = str[i];
				
            end++;
				
        
			} else  {
			
            str[i] = 0;
				
        
			}
    
		}

	}


}