public class GPTCloneBench  {

public static boolean contains(String source, String needle)  {
	
    if (needle == null || needle.isEmpty())
        return true;
		
    if (source == null || source.isEmpty())
        return false;
		
      
    Map<Character, Integer> frequency = new HashMap<Character, Integer>();
		
      
    for (char c : source.toCharArray())
        frequency.put(c, frequency.getOrDefault(c, 0) + 1);
		
    for (char c : needle.toCharArray())  {
		
        if (!frequency.containsKey(c) || frequency.get(c) == 0)
            return false;
			
        frequency.put(c, frequency.get(c) - 1);
			
    
		}
    return true;
		

	}


}