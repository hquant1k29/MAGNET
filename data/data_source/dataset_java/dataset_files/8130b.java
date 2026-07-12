public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	
    List<Character> list = new ArrayList<>();
		
    StringBuilder noDupes = new StringBuilder();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        Character c = s.charAt(i);
			
        if (!list.contains(c))  {
			
            list.add(c);
				
            noDupes.append(c);
				
        
			}
    
		}
    return noDupes.toString();
		

	}


}