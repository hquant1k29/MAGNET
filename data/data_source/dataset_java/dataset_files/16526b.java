public class GPTCloneBench  {

public static void removeDuplicates(char[] str)  {
	
    int map = 0;
		
    for (char i : str)  {
		
        if ((map & (1 << (i - 'a'))) > 0) i = 0;
			
        else map |= 1 << (i - 'a');
			
    
		}

	}


}