public class GPTCloneBench  {

public static void removeDuplicates1 (char [] str)  {
	
    HashSet<Character> set = new HashSet<>();
		
    for (int i = 0;
		 i < str.length;
		 i++)  {
		
        if (!set.add(str[i]))  {
			
            str[i] = 0;
				
        
			}
    
		}

	}


}