public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String name = "AnuvratAnuvra";
		
    char[] arr = name.toCharArray();
		
    HashMap<Character, Integer> map = new HashMap<>();
		
    for (char val : arr)  {
		
        if (map.containsKey(val))  {
			
            Integer value = map.get(val);
				
            map.replace(val, value + 1);
				
        
			} else  {
			
            map.put(val, 1);
				
        
			}
    
		}
    for (Entry<Character, Integer> entry : map.entrySet())  {
		
        if (entry.getValue() > 1)  {
			
            Character key = entry.getKey();
				
            Object value = entry.getValue();
				
            System.out.println(key + ":" + value);
				
        
			}
    
		}

	}


}