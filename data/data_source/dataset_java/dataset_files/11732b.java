public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    HashMap < Character, Integer > map = new HashMap < Character, Integer > ();
		 
    for (int i=0;
		 i < arr.length;
		 i++)  {
		
        char currentChar = arr[i];
			
        if (!map.containsKey(currentChar))  {
			
            map.put(currentChar, 1);
				
        
			} else  {
			
            int currentValue = map.get(currentChar);
				
            map.put(currentChar, ++currentValue);
				
        
			}
    
		}
    Set<Entry<Character,Integer>> set=map.entrySet();
		
    for(Entry<Character,Integer>entry:set) {
		
        if(entry.getValue()>1) {
			
            Character key=entry.getKey();
				
            Object value=entry.getValue();
				
            System.out.println(key+":"+value);
				
        
			}
    
		}

	}


}