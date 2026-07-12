public class GPTCloneBench  {

public static boolean containsV4(String a, String b)  {
	
    boolean status = true;
		
    Map<Character, Integer> mapA = new HashMap<Character, Integer>();
		
    Map<Character, Integer> mapB = new HashMap<Character, Integer>();
		
    for (int i = 0;
		 i < a.length();
		 i++)  {
		
        char c = a.charAt(i);
			
        int val = 0;
			
        if (mapA.containsKey(c))  {
			
            val = mapA.get(c);
				
        
			}
        mapA.put(c, ++val);
			
    
		}
    for (int i = 0;
		 i < b.length();
		 i++)  {
		
        char c = b.charAt(i);
			
        int val = 0;
			
        if (mapB.containsKey(c))  {
			
            val = mapB.get(c);
				
        
			}
        mapB.put(c, ++val);
			
    
		}
    for (Map.Entry<Character, Integer> entry : mapA.entrySet())  {
		
        if ((!mapB.containsKey(entry.getKey())) || (entry.getValue() > mapB.get(entry.getKey())))  {
			
            status = false;
				
        
			}
    
		}
    return status;
		

	}


}