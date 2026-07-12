public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    HashMap <String, Integer> letterCountMap = new HashMap <String, Integer> ();
		
    char [] c = s.toCharArray ();
		
    for (int i = 0;
		 i < c.length;
		 i ++)  {
		
        Integer count = 0;
			
        if (letterCountMap.containsKey(String.valueOf(c[i])))  {
			
            count = letterCountMap.get(String.valueOf(c[i])) + 1;
				
        
			} else  {
			
            count = 1;
				
        
			}
        letterCountMap.put(String.valueOf(c[i]), count);
			
    
		}
    for (Map.Entry <String, Integer> entry : letterCountMap.entrySet())  {
		
        System.out.println (entry.getValue () + "( for" + entry.getKey () + " )");
			
    
		}

	}


}