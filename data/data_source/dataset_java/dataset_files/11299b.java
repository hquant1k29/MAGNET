public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			
        Map<Character, Integer> map = new HashMap<Character, Integer>();
			
        for (int i = 0;
			 i < length;
			 i++)  {
			
            char c = ch[i];
				
            if (map.containsKey(c))  {
				
                map.put(c,  map.get(c) + 1);
					
            
				} else  {
				
                map.put(c, 1);
					
            
				}
        
			}
        for (Map.Entry<Character, Integer> entry : map.entrySet())  {
			
            System.out.println("Number of Occurrence of '" + entry.getKey() + "' is: " + entry.getValue());
				
        
			}
    
		}

	}


}