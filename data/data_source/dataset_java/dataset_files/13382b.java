public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    Map < Character, Integer > letterCountMap = new LinkedHashMap <> ();
		
    for (char c : s.toCharArray ())  {
		
        letterCountMap.put(c, letterCountMap.getOrDefault(c, 0) + 1);
			
    
		}
    letterCountMap.forEach((key,value) -> System.out.println(value + "( for" + key + " )"));
		

	}


}