public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String name = "AnuvratAnuvra";
		
    char[] arr = name.toCharArray();
		
    HashMap<Character, Integer> map = new HashMap<>();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        char c = arr[i];
			
        int count = map.getOrDefault(c, 0) + 1;
			
        map.put(c, count);
			
    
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