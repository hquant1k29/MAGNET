public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        Map<Character, Integer> map = new HashMap<Character, Integer>();
			
        for (int i=0;
			i<str.length();
			i++)  {
			
            char temp=str.charAt(i);
				
            if(map.containsKey(temp))  {
				
                map.put(temp, map.get(temp)+1);
					
            
				}
            else  {
				
                map.put(temp, 1);
					
            
				}
        
			}
        for(Map.Entry<Character, Integer> item : map.entrySet)  {
			
            System.out.println("Number of Occurrence of '" + item.getKey() + "' is: " + item.getValue());
				
        
			}
    
		}

	}


}