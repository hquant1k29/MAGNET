public class GPTCloneBench  {

public static void removeDuplicates2 (char [] str)  {
	
    HashSet<Character> set = new HashSet<>();
		
    int writeIndex = 0;
		
    for (char c : str)  {
		
        if (set.add(c))  {
			
            str[writeIndex++] = c;
				
        
			}
    
		}
    Arrays.fill(str, writeIndex, str.length, (char)0);
		

	}


}