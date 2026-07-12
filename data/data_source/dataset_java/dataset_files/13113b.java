public class GPTCloneBench  {

 static String removeDuplicates (String s)  {
	
    StringBuilder sb = new StringBuilder();
		
    Set<Character> noDupes = new HashSet<>();
		
    for(char c : s.toCharArray())  {
		
        if(!noDupes.contains(c))  {
			
            noDupes.add(c);
				
            sb.append(c);
				
        
			}
    
		}
    return sb.toString();
		

	}


}