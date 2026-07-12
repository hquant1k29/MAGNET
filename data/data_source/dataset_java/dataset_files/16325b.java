public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	 
    char[] chars = s.toCharArray();
		 
    Set<Character> set = new LinkedHashSet<Character>();
		 
    for (char c : chars)  {
		 
        set.add(c);
			 
    
		} 
  
    StringBuilder sb = new StringBuilder();
		 
    for (Character c : set)  {
		 
        sb.append(c);
			 
    
		} 
    return sb.toString();
		 

	}


}