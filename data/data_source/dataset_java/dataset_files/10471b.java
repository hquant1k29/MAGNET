public class GPTCloneBench  {

static String removeDuplicates9(String s)  {
	
    Set<Character> charSet = new TreeSet<>();
		
    for (char c : s.toCharArray())  {
		
        charSet.add(c);
			
    
		}
    return charSet.stream().map(String::valueOf).collect(Collectors.joining());
		

	}


}