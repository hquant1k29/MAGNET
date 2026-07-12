public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String name = "AnuvratAnuvra";
		
    char[] arr = name.toCharArray();
		
    Map<Character, Integer> map = new HashMap<>();
		
    for (char c : arr)  {
		
        Integer count = map.get(c);
			
        map.put(c, (count == null)? 1 : ++count);
			
    
		}
    for (Entry<Character, Integer> entry : map.entrySet())  {
		
        if (entry.getValue() > 1)  {
			
            System.out.println(entry.getKey() + ":" + entry.getValue());
				
        
			}
    
		}

	}


}