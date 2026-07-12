public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        Map<Character, Integer> map = new HashMap<Character, Integer>();
			
        for (int i=0;
			i<str.length();
			i++)  {
			
            char c=str.charAt(i);
				
            if(map.containsKey(c))  {
				
                map.put(c, map.get(c)+1);
					
            
				}
            else  {
				
                map.put(c, 1);
					
            
				}
        
			}
        for(Map.Entry<Character, Integer> item : map.entrySet) {
			
            System.out.println("Number of Occurrence of '" + item.getKey() + "' is: " + item.getValue());
				
        
			}
    
		}

	}


}