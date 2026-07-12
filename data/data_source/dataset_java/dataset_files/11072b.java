public class GPTCloneBench  {

 public static void removeDuplicates(char[] str)  {
	 
    int map = 0;
		
    for (int i = 0;
		 i < str.length;
		 i++)  {
		
        int bit = (str[i] - 'a');
			
        if ((map & (1 << bit)) > 0)
            str[i] = '\u0000';
			
        else
            map = (map | (1 << bit));
			
    
		}

	}


}