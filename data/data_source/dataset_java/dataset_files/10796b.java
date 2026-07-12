public class GPTCloneBench  {

public static void removeDuplicates(char[] str)  {
	
    int map = 0;
		
    for (int i = 0;
		 i < str.length;
		 i++)  {
		
        int value = 1 << (str[i] - 'a');
			
        if ((map & value) != 0)  {
			
            str[i] = 0;
				
        
			} else  {
			
            map |= value;
				
        
			}
    
		}

	}


}