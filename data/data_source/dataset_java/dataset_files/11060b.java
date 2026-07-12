public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String name = "AnuvratAnuvrat";
		
    char[] chars = name.toCharArray();
		
    Hashtable<Character, Integer> hashtable = new Hashtable<>();
		
    for (char c : chars)  {
		
        hashtable.put(c, hashtable.getOrDefault(c, 0) + 1);
			
    
		}
    for(Map.Entry<Character, Integer> entry: hashtable.entrySet())  {
		
        if(entry.getValue() > 1)  {
			
            System.out.println(entry.getKey() + ":" + entry.getValue());
				
        
			}
    
		}

	}


}