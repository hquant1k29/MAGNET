public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    HashMap < Character, Integer > map = new HashMap < Character, Integer > ();
		 
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if (map.containsKey(arr[i]))  {
			
            int value = map.get(arr[i]);
				
            map.put(arr[i], ++value);
				
        
			} else  {
			
            map.put(arr[i], 1);
				
        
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