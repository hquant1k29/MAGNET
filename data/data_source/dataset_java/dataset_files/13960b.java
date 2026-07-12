public class GPTCloneBench  {

 public static boolean contains(String a, String b)  {
	
    Map<Character, Integer> mapA = new HashMap<>();
		    for(int i=0;
		 i<a.length();
		 i++)  {
		
        char currChar = a.charAt(i);
			
        if (!mapA.containsKey(currChar))
            mapA.put(currChar, 1);
			
        else 
            mapA.put(currChar, mapA.get(currChar)+1);
			
    
		}    for(int i=0;
		 i<b.length();
		 i++)  {
		
        char currChar = b.charAt(i);
			
        if (!mapA.containsKey(currChar))
            return false;
			
    
		}    return true;
		

	}


}