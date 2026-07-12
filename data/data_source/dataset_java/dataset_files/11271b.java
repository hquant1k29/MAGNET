public class GPTCloneBench  {

public static String removeAdjacentDuplicates(String input) {
	
    List<Character> list = new ArrayList<>();
		
    for(char c : input.toCharArray()) {
		
        if(list.isEmpty() || list.get(list.size() - 1) != c)
            list.add(c);
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for(char c : list)
        sb.append(c);
		
    return sb.toString();
		

	}


}