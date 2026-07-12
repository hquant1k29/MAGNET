public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	
    Set<Character> set = new LinkedHashSet<>();
		
    StringBuilder noDupes = new StringBuilder();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        Character c = s.charAt(i);
			
        if (!set.contains(c))  {
			
            set.add(c);
				
            noDupes.append(c);
				
        
			}
    
		}
    return noDupes.toString();
		

	}


}