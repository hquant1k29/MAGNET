public class GPTCloneBench  {

 public static void removeDuplicates (char [] str)  {
	
    int map = 0;
		
    for (int i = 0;
		
    i < str.length;
		 i++)  {
		
        int index = (int)(str[i] - 'a');
			
        if ((map & (1<<index)) == 0) map |= 1 << index;
			
        else str[i] = '\u0000';
			 
    
		}

	}


}