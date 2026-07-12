public class GPTCloneBench  {

 public static boolean contains(String a, String b)  {
	
    Map<Character, Integer> mapA = new HashMap<>();
		    for(int i = 0;
		 i < a.length();
		 i++)  {
		
        char c = a.charAt(i);
			
        mapA.putIfAbsent(c, 0);
			
        mapA.put(c, mapA.get(c) + 1);
			
    
		}    for(int i = 0;
		 i < b.length();
		 i++)  {
		
        char c = b.charAt(i);
			
        if(!mapA.containsKey(c))
            return false;
			
    
		}    return true;
		

	}


}