public class GPTCloneBench  {

public static void removeDuplicates(char[] str)  {
	
    int map = 0;
		
    int index = 0;
		
    for (char c : str)  {
		
        if ((map & (1 << c - 'a')) != 0)  {
			
            str[index] = 0;
				
        
			} else  {
			
            map |= 1 << (c - 'a');
				 
        
			}
        index++;
			
    
		}

	}


}