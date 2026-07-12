public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    Map < Character, Integer > charMap = new HashMap<Character, Integer>();
		
    for (char c : arr)  {
		
        if (charMap.containsKey (c))  {
			
            Integer count = charMap.get(c) + 1;
				
            charMap.put(c, count);
				
        
			} else  {
			
            charMap.put(c, 1);
				
        
			}
    
		}
    for (Entry < Character, Integer > entry : charMap.entrySet ())  {
		
        if (entry.getValue () > 1)  {
			
            Character key = entry.getKey ();
				
            Object value = entry.getValue ();
				
            System.out.println (key + ":" + value);
				
        
			}
    
		}

	}


}