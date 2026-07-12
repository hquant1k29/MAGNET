public class GPTCloneBench  {

private static char findFirstCharacter(String s)  {
	
    Set<Character> duplicated = new HashSet<>();
		
    Set<Character> unique = new LinkedHashSet<>();
		
    for (char c : s.toCharArray())  {
		
        if (!unique.contains(c) && !duplicated.contains(c)) unique.add(c);
			
        else  {
			
            unique.remove(c);
				
            duplicated.add(c);
				
        
			}
    
		}
    return unique.isEmpty() ? '_' : unique.iterator().next();
		

	}


}