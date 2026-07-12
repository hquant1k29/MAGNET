public class GPTCloneBench  {

 static String removeDuplicates (String s)  {
	
    List<Character> noDupes = new ArrayList<>();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        char c = s.charAt(i);
			
        if (!noDupes.contains(c))  {
			
            noDupes.add(c);
				
        
			} 
    
		}
    return noDupes.stream().map(String::valueOf).collect(Collectors.joining());
		

	}


}