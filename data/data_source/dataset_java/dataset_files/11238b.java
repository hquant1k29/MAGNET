public class GPTCloneBench  {

 public static boolean contains (String a, String b)  {
	
    Map<Character, Integer> mapA = new HashMap<>();
		
    Map<Character, Integer> mapB = new HashMap<>();
		    for (char c : a.toCharArray())  {
		
      if (mapA.containsKey(c))
        mapA.put(c, mapA.get(c) + 1);
			
      else
        mapA.put(c, 1);
			
    
		}    for (char c : b.toCharArray())  {
		
      if (mapB.containsKey(c))
        mapB.put(c, mapB.get(c) + 1);
			
      else
        mapB.put(c, 1);
			
    
		}    boolean status = true;
		
    for (Character key : mapA.keySet())  {
		
      if (!(mapB.containsKey(key) && (mapA.get(key) <= mapB.get(key))))
        status = false;
			
    
		}
    return status;
		

	}


}