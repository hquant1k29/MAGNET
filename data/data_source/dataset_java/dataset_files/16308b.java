public class GPTCloneBench  {

 static String removeDuplicates (String s)  {
	
    Set<Character> noDupes = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < s.length ();
		 i ++)  {
		
        noDupes.add(s.charAt(i));
			
    
		}
    return noDupes.stream()
        .map(String::valueOf)
        .collect(Collectors.joining());
		

	}


}