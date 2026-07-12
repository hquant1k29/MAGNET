public class GPTCloneBench  {

 public static boolean contains(String a, String b)  {
	
    Map<Character, Integer> mapA = new HashMap<>();
		
    Map<Character, Integer> mapB = new HashMap<>();
		    for(int i = 0;
		 i < a.length();
		 i++) {
		
        char curr = a.charAt(i);
			
        mapA.merge(curr, 1, Integer::sum);
			
    
		}    for(int i = 0;
		 i < b.length();
		 i++) {
		
        char curr = b.charAt(i);
			
        mapB.merge(curr, 1, Integer::sum);
			
    
		}    boolean status = true;
		
    for(Character key : mapA.keySet())  {
		
        if (!(mapB.containsKey(key) && (mapA.get(key) <= mapB.get(key))))
            status = false;
			
    
		}
    return status;
		

	}


}