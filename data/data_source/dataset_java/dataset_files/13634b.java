public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String name = "AnuvratAnuvra";
		
    Map<Character, Integer> charCountMap = new LinkedHashMap<>();
		
    for (int i = 0;
		 i < name.length();
		 i++)  {
		
        char charAt = name.charAt(i);
			
        charCountMap.put(charAt, charCountMap.getOrDefault(charAt, 0) + 1);
			
    
		}
    charCountMap.entrySet().forEach(e ->  {
		
        if(e.getValue() > 1)  {
			
            System.out.println(e.getKey() + ":" + e.getValue());
				
        
			}
    
		});
		

	}


}