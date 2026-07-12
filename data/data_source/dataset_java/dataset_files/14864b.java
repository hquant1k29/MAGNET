public class GPTCloneBench  {

  public static void removeDuplicates (char [] str)  {
	
    int[] checkedChars = new int[26];
		
    for (int i = 0;
		
    i < str.length;
		 i ++)  {
		
        int index = (int)(str[i] - 'a');
			
        if (checkedChars[index] == 0)  {
			 
            checkedChars[index] = 1;
				 
        
			} else  {
			
            str[i] = 0;
				 
        
			}
    
		}

	}


}