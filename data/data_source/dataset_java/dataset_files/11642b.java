public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase();
		
    List<Character> chars = str.chars().mapToObj(e -> (char)e).collect(Collectors.toList());
		
    Set<Character> charSet = new HashSet<>(chars);
		
    for (char c : charSet)  {
		
        int occurrences = Collections.frequency(chars, c);
			
        if (occurrences > 1)  {
			
            System.out.println("'" + c + "' comes " + occurrences + " times.");
				
        
			}
    
		}

	}


}