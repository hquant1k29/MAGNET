public class GPTCloneBench  {

 static String removeDuplicates (String s)  {
	
    Set<Character> noDupes = new HashSet<>();
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        char c = s.charAt(i);
			
        if (!noDupes.contains(c))  {
			
            noDupes.add(c);
				
            sb.append(c);
				
        
			} 
    
		}
    return sb.toString();
		

	}


}