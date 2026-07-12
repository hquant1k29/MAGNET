public class GPTCloneBench  {

public static void removeDuplicates(char[] str)  {
	
    int map = 0;
		
    int index = 0;
		
    while (index < str.length)  {
		
        if ((map & (1 << str[index] - 'a')) == 0)  {
			
            map |= 1 << (str[index] - 'a');
				
        
			} else  {
			
            str[index] = 0;
				
        
			}
        index++;
			
    
		}

	}


}