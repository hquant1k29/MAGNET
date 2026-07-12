public class GPTCloneBench  {

  public static void removeDuplicates (char [] str)  {
	
    java.util.Set<Character> charactersSet = new HashSet<>();
		
    for (int i = 0;
		
    i < str.length;
		 i++)  {
		
        if (!charactersSet.add(str[i]))  {
			
            str[i] = 0;
				 
        
			}
    
		}

	}


}