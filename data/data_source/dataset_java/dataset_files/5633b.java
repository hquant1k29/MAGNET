public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    HashMap <Character, Integer> letterCountMap = new HashMap <Character, Integer> ();
		
    for (int i = 0;
		 i < s.length();
		 i ++)  {
		
        Integer count = 0;
			
        if (letterCountMap.containsKey(s.charAt(i)))  {
			
            count = letterCountMap.get(s.charAt(i)) + 1;
				
        
			} else  {
			
            count = 1;
				
        
			}
        letterCountMap.put (s.charAt(i), count);
			
    
		}
    for (Map.Entry <String, Integer> entry : letterCountMap.entrySet ())  {
		
        System.out.println (entry.getValue() + "( for" + entry.getKey() + " )");
			
    
		}

	}


}