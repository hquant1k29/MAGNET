public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	
    StringBuilder noDupes = new StringBuilder();
		
    List<Character> list = new ArrayList<Character>();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        char ch = s.charAt(i);
			
        if (!list.contains(ch))  {
			
            noDupes.append(ch);
				
            list.add(ch);
				
        
			}
    
		}
    return noDupes.toString();
		

	}


}