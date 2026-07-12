public class GPTCloneBench  {

private static char findFirstCharacter (String s)  {
	
    List<Character> unique = new ArrayList<>();
		
    List<Character> seen = new ArrayList<>();
		
    for (char c : s.toCharArray())  {
		
        if (seen.contains(c)) unique.remove((Character) c);
			
        else  {
			 seen.add(c);
				 unique.add(c);
				 
			}
    
		}
    return unique.isEmpty() ? '_' : unique.get(0);
		

	}


}