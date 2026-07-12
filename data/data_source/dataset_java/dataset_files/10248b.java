public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    Map<Character, Integer> counts = new HashMap<>();
		
    for(char c : s.toCharArray())  {
		
        counts.put(c, counts.getOrDefault(c, 0) + 1);
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for(Map.Entry<Character, Integer> e : counts.entrySet())  {
		
        sb.append(e.getValue()).append(e.getKey());
			
    
		}
    return sb.toString();
		

	}


}