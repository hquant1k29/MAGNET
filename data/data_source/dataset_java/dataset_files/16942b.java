public class GPTCloneBench  {

public static void removeDuplicates (char [] str)  {
	
    java.util.List<Character> charactersList = new ArrayList<>();
		
    for (int i = 0;
		
    i < str.length;
		 i++)  {
		
        if (!charactersList.contains(str[i]))  {
			
            charactersList.add(str[i]);
				 
        
			} else  {
			
            str[i] = 0;
				 
        
			}
    
		}

	}


}