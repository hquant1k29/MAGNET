public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    Map<Character, Integer> letterCountMap = new Hashtable<>();
		
    for(Character c : s.toCharArray()) {
		
        Integer count = letterCountMap.get(c);
			
        letterCountMap.put(c, (count==null) ? 1 : count+1);
			
    
		}
    letterCountMap.forEach((key,value) -> System.out.println(value + " (for" + key + " )"));
		

	}


}